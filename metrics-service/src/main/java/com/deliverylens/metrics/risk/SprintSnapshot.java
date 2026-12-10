package com.deliverylens.metrics.risk;

import java.time.LocalDate;

public record SprintSnapshot(Long sprintId,
                             int totalStories,
                             int completedStories,
                             int blockedStories,
                             int inProgressStories,
                             int totalPoints,
                             int completedPoints,
                             LocalDate startDate,
                             LocalDate endDate) {


}
