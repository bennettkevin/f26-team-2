package com.example.LocalGuide.dto;

public record GuideTourStatisticsResponse(Long tourId,
    String tourName,
    int totalTimeslots,
    int availableTimeslots,
    int unavailableTimeslots
) {
    
}
