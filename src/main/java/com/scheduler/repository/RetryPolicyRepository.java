package com.scheduler.repository;

import com.scheduler.entity.RetryPolicy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RetryPolicyRepository extends JpaRepository<RetryPolicy, Long> {
}