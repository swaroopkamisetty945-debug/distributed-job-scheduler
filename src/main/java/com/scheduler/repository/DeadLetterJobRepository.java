package com.scheduler.repository;

import com.scheduler.entity.DeadLetterJob;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeadLetterJobRepository extends JpaRepository<DeadLetterJob, Long> {

}