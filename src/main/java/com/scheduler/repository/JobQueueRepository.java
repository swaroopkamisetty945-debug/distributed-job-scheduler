package com.scheduler.repository;

import com.scheduler.entity.JobQueue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobQueueRepository extends JpaRepository<JobQueue, Long> {
}