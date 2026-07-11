package com.scheduler.entity;

import jakarta.persistence.*;
import com.scheduler.enums.RetryStrategy;
import lombok.*;

@Entity
@Table(name = "retry_policies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RetryPolicy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer maxRetries;

    private Integer retryDelay;

    @Enumerated(EnumType.STRING)
    private RetryStrategy strategy;
}