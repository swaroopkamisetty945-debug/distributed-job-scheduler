package com.scheduler.controller;

import com.scheduler.entity.Worker;
import com.scheduler.service.WorkerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workers")
public class WorkerController {

    private final WorkerService service;

    public WorkerController(WorkerService service) {
        this.service = service;
    }

    @PostMapping
    public Worker register(@RequestBody Worker worker) {
        return service.register(worker);
    }

    @GetMapping
    public List<Worker> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Worker getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Worker update(@PathVariable Long id,
                         @RequestBody Worker worker) {
        return service.update(id, worker);
    }

    @PutMapping("/{id}/heartbeat")
    public Worker heartbeat(@PathVariable Long id) {
        return service.heartbeat(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}