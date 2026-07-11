package com.scheduler.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "dead_letter_jobs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeadLetterJob {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reason;

    @OneToOne
    private Job job;
}