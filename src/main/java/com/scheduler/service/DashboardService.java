package com.scheduler.service;

import com.scheduler.dto.DashboardResponse;
import com.scheduler.enums.JobStatus;
import com.scheduler.enums.WorkerStatus;
import com.scheduler.repository.JobRepository;
import com.scheduler.repository.WorkerRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final JobRepository jobRepository;
    private final WorkerRepository workerRepository;

    public DashboardService(JobRepository jobRepository,
                            WorkerRepository workerRepository) {

        this.jobRepository = jobRepository;
        this.workerRepository = workerRepository;
    }

    public DashboardResponse getDashboard() {

        return DashboardResponse.builder()
                .totalJobs(jobRepository.count())
                .queuedJobs(jobRepository.countByStatus(JobStatus.QUEUED))
                .runningJobs(jobRepository.countByStatus(JobStatus.RUNNING))
                .completedJobs(jobRepository.countByStatus(JobStatus.COMPLETED))
                .deadLetterJobs(jobRepository.countByStatus(JobStatus.DEAD_LETTER))
                .totalWorkers(workerRepository.count())
                .onlineWorkers(workerRepository.countByStatus(WorkerStatus.ONLINE))
                .build();
    }
}