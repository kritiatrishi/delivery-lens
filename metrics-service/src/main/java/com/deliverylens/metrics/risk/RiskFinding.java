package com.deliverylens.metrics.risk;

import com.deliverylens.metrics.model.SprintHealth;

public record RiskFinding (String ruleId, SprintHealth level, String reason){
}
