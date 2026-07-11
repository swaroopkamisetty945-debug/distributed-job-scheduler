package com.scheduler.controller;

import com.scheduler.entity.JobQueue;
import com.scheduler.service.JobQueueService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job-queues")
public class JobQueueController {

    private final JobQueueService service;

    public JobQueueController(JobQueueService service) {
        this.service = service;
    }

    @PostMapping
    public JobQueue create(@RequestBody JobQueue queue) {
        return service.save(queue);
    }

    @GetMapping
    public List<JobQueue> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public JobQueue getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}