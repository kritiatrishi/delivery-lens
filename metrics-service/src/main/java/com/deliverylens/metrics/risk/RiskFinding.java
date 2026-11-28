package com.deliverylens.metrics.risk;

import com.deliverylens.metrics.dto.SprintHealthResponse;

public record RiskFinding (String ruleId, SprintHealthResponse level, String reason){
}
