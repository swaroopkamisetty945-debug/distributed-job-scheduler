package com.scheduler.repository;

import com.scheduler.entity.Job;
import com.scheduler.enums.JobStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findByStatus(JobStatus status);

    List<Job> findAllByOrderByPriorityDesc();

    long countByStatus(JobStatus status);
}