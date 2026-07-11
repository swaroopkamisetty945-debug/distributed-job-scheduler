package com.scheduler.service;

import com.scheduler.entity.Worker;
import com.scheduler.enums.WorkerStatus;
import com.scheduler.repository.WorkerRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class WorkerService {

    private final WorkerRepository repository;

    public WorkerService(WorkerRepository repository) {
        this.repository = repository;
    }

    // Register a new worker
    public Worker register(Worker worker) {

        worker.setStatus(WorkerStatus.ONLINE);
        worker.setActiveJobs(0);
        worker.setLastHeartbeat(LocalDateTime.now());

        return repository.save(worker);
    }

    // Get all workers
    public List<Worker> getAll() {
        return repository.findAll();
    }

    // Get worker by ID
    public Worker getById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    // Update heartbeat
    public Worker heartbeat(Long id) {

        Worker worker = repository.findById(id).orElseThrow();

        worker.setLastHeartbeat(LocalDateTime.now());

        return repository.save(worker);
    }

    // Update worker
    public Worker update(Long id, Worker updatedWorker) {

        Worker worker = repository.findById(id).orElseThrow();

        worker.setWorkerName(updatedWorker.getWorkerName());
        worker.setIpAddress(updatedWorker.getIpAddress());
        worker.setCapacity(updatedWorker.getCapacity());
        worker.setStatus(updatedWorker.getStatus());

        return repository.save(worker);
    }

    // Delete worker
    public void delete(Long id) {
        repository.deleteById(id);
    }
}