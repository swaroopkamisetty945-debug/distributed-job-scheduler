package com.scheduler.repository;

import com.scheduler.entity.Worker;
import com.scheduler.enums.WorkerStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WorkerRepository extends JpaRepository<Worker, Long> {

    Optional<Worker> findFirstByStatusOrderByActiveJobsAsc(WorkerStatus status);

    long countByStatus(WorkerStatus status);

}