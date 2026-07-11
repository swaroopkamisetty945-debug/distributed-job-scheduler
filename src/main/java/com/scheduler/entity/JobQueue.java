package com.scheduler.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "job_queues")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobQueue extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private Integer priority;

    private Integer concurrencyLimit;

    private boolean paused;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;
}