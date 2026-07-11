package com.scheduler.service;

import com.scheduler.entity.Job;
import com.scheduler.enums.JobStatus;
import com.scheduler.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    private final JobRepository repository;

    public JobService(JobRepository repository) {
        this.repository = repository;
    }

    public List<Job> getPendingJobs() {
        return repository.findByStatus(JobStatus.QUEUED);
    }

    public List<Job> getPriorityJobs() {
        return repository.findAllByOrderByPriorityDesc();
    }

    public Job save(Job job) {
        return repository.save(job);
    }

    public List<Job> getAll() {
        return repository.findAll();
    }

    public Job getById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}