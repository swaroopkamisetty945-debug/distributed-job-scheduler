package com.scheduler.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardResponse {

    private long totalJobs;
    private long queuedJobs;
    private long runningJobs;
    private long completedJobs;
    private long deadLetterJobs;
    private long totalWorkers;
    private long onlineWorkers;
}