package com.deliverylens.metrics.controller;

import com.deliverylens.metrics.dto.SprintHealthResponse;
import com.deliverylens.metrics.dto.SprintSummary;
import com.deliverylens.metrics.model.Status;
import com.deliverylens.metrics.model.StoryMetric;
import com.deliverylens.metrics.service.RiskService;
import com.deliverylens.metrics.service.StoryMetricService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/metrics")
@RequiredArgsConstructor
public class StoryMetricController {
    private final StoryMetricService service;
    private final RiskService riskService;

    @PostMapping("/stories")
    public StoryMetric createStoryMetric(@RequestBody StoryMetric storyMetric) {
        return service.createStory(storyMetric);
    }

    @GetMapping("/sprint/{sprintId}")
    public List<StoryMetric> getBySprint(@PathVariable Long sprintId) {
        return service.getStoryBySprint(sprintId);
    }

    @PatchMapping("/{id}/status")
    public StoryMetric updateStoryMetric(@PathVariable Long id, @RequestParam Status status) {
        return service.updateStory(id, status);
    }

    @GetMapping("/sprint/{sprintId}/summary")
    public SprintSummary getSprintSummary(@PathVariable Long sprintId) {
        return service.getSprintSummary(sprintId);
    }

    @GetMapping("/sprint/{sprintId}/health")
    public SprintHealthResponse getSprintHealth(@PathVariable Long sprintId) {
        return riskService.getSprintHealth(sprintId);
    }
}
