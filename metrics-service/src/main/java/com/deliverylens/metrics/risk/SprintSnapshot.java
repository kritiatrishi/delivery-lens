package com.deliverylens.metrics.risk;

public record SprintSnapshot(Long sprintId,
                             int totalStories,
                             int completedStories,
                             int blockedStories,
                             int inProgressStories,
                             int totalPoints,
                             int completedPoints) {


}
