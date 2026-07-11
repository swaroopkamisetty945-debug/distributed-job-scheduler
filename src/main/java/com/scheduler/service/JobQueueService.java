package com.scheduler.service;

import com.scheduler.entity.JobQueue;
import com.scheduler.repository.JobQueueRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobQueueService {

    private final JobQueueRepository repository;

    public JobQueueService(JobQueueRepository repository) {
        this.repository = repository;
    }

    public JobQueue save(JobQueue queue) {
        return repository.save(queue);
    }

    public List<JobQueue> getAll() {
        return repository.findAll();
    }

    public JobQueue getById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}