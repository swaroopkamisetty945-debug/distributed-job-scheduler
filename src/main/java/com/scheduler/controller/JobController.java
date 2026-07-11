package com.scheduler.controller;

import com.scheduler.entity.Job;
import com.scheduler.service.JobService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService service;

    public JobController(JobService service) {
        this.service = service;
    }

    @PostMapping
    public Job create(@RequestBody Job job) {
        return service.save(job);
    }

    @GetMapping
    public List<Job> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Job getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}