package com.deliverylens.metrics.risk;

import com.deliverylens.metrics.model.SprintHealth;

import java.util.Optional;

public class BlockedStoriesRule implements RiskRule {

    @Override
    public Optional<RiskFinding> evaluate(SprintSnapshot snapshot) {
        if (snapshot.blockedStories() >= 2) {
            return Optional.of(new RiskFinding("BLOCKED_STORIES", SprintHealth.RED, snapshot.blockedStories() + " stories are blocked"));
        }
        if (snapshot.blockedStories() == 1) {
            return Optional.of(new RiskFinding("BLOCKED_STORIES", SprintHealth.YELLOW, snapshot.blockedStories() + " 1 story is blocked"));
        }
        return Optional.empty();
    }
}
