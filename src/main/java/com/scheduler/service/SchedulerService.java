package com.scheduler.service;

import com.scheduler.entity.DeadLetterJob;
import com.scheduler.entity.Job;
import com.scheduler.entity.JobExecution;
import com.scheduler.entity.Worker;
import com.scheduler.enums.JobStatus;
import com.scheduler.enums.WorkerStatus;
import com.scheduler.repository.DeadLetterJobRepository;
import com.scheduler.repository.JobExecutionRepository;
import com.scheduler.repository.JobRepository;
import com.scheduler.repository.WorkerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SchedulerService {

    private static final Logger logger =
            LoggerFactory.getLogger(SchedulerService.class);

    private final JobRepository jobRepository;
    private final WorkerRepository workerRepository;
    private final JobExecutionRepository jobExecutionRepository;
    private final DeadLetterJobRepository deadLetterJobRepository;

    public SchedulerService(JobRepository jobRepository,
                            WorkerRepository workerRepository,
                            DeadLetterJobRepository deadLetterJobRepository,
                            JobExecutionRepository jobExecutionRepository) {

        this.jobRepository = jobRepository;
        this.workerRepository = workerRepository;
        this.deadLetterJobRepository = deadLetterJobRepository;
        this.jobExecutionRepository = jobExecutionRepository;
    }

    @Scheduled(fixedDelay = 5000)
    public void executeJobs() {

        List<Job> jobs = jobRepository.findByStatus(JobStatus.QUEUED);

        logger.info("==========================================");
        logger.info("Scheduler Running...");
        logger.info("Queued Jobs : {}", jobs.size());

        for (Job job : jobs) {

            Worker worker = workerRepository
                    .findFirstByStatusOrderByActiveJobsAsc(WorkerStatus.ONLINE)
                    .orElse(null);

            if (worker == null) {
                logger.warn("No ONLINE Worker Available.");
                break;
            }

            // Assign Worker
            worker.setActiveJobs(worker.getActiveJobs() + 1);
            workerRepository.save(worker);

            logger.info("------------------------------------------");
            logger.info("Assigned Job : {}", job.getJobName());
            logger.info("Worker : {}", worker.getWorkerName());

            // Create execution history
            JobExecution execution = new JobExecution();
            execution.setJob(job);
            execution.setWorker(worker);
            execution.setStartTime(LocalDateTime.now());
            execution.setStatus(JobStatus.RUNNING);

            jobExecutionRepository.save(execution);

            job.setStatus(JobStatus.RUNNING);
            jobRepository.save(job);

            try {

                // Simulate execution
                Thread.sleep(2000);

                // Demo Failure
                if (job.getRetryCount() < 2) {
                    throw new RuntimeException("Simulated Job Failure");
                }

                // Success
                job.setStatus(JobStatus.COMPLETED);
                jobRepository.save(job);

                execution.setEndTime(LocalDateTime.now());
                execution.setExecutionTime(
                        Duration.between(
                                execution.getStartTime(),
                                execution.getEndTime()
                        ).toMillis()
                );
                execution.setStatus(JobStatus.COMPLETED);

                jobExecutionRepository.save(execution);

                logger.info("Job Completed Successfully.");

            } catch (Exception e) {

                logger.warn("Job Failed : {}", job.getJobName());

                job.setRetryCount(job.getRetryCount() + 1);

                execution.setEndTime(LocalDateTime.now());
                execution.setExecutionTime(
                        Duration.between(
                                execution.getStartTime(),
                                execution.getEndTime()
                        ).toMillis()
                );
                execution.setStatus(JobStatus.FAILED);

                jobExecutionRepository.save(execution);

                if (job.getRetryCount() >= job.getMaxRetries()) {

                    DeadLetterJob deadJob = DeadLetterJob.builder()
                            .reason("Maximum Retry Limit Exceeded")
                            .job(job)
                            .build();

                    deadLetterJobRepository.save(deadJob);

                    job.setStatus(JobStatus.DEAD_LETTER);

                    logger.error("Moved To Dead Letter Queue.");

                } else {

                    job.setStatus(JobStatus.QUEUED);

                    logger.warn("Retry Count : {}", job.getRetryCount());

                }

                jobRepository.save(job);
            }

            // Release Worker
            worker.setActiveJobs(worker.getActiveJobs() - 1);
            workerRepository.save(worker);

            logger.info("Worker Released.");
            logger.info("------------------------------------------");
        }

        logger.info("==========================================");
    }
}