package com.deliverylens.metrics.risk;

import java.util.*;
public interface RiskRule {
    Optional<RiskFinding> evaluate(SprintSnapshot snapshot);
}
