package com.firstclub.membership.service;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.firstclub.membership.model.Tier;
import com.firstclub.membership.model.UserProfile;
import com.firstclub.membership.model.UserProfile.OrderEvent;

@Component
public class TierRuleEngine {

    private final int windowDays;

    public TierRuleEngine(@Value("${app.tier.evaluation-window-days:30}") int windowDays) {
        this.windowDays = windowDays;
    }

    public boolean qualifies(UserProfile user, Tier tier) {
        Instant cutoff = Instant.now().minus(Duration.ofDays(windowDays));
        int count = 0;
        long total = 0L;
        for (OrderEvent e : user.getRecentOrders()) {
            if (e.getAt().isAfter(cutoff)) {
                count++;
                total += e.getAmountMinor();
            }
        }

        boolean ordersOk = tier.getMinOrdersInWindow() == null || count >= tier.getMinOrdersInWindow();
        boolean valueOk = tier.getMinOrderValueInWindow() == null || total >= tier.getMinOrderValueInWindow();
        List<String> allowed = tier.getAllowedCohorts();
        boolean cohortOk = allowed == null || allowed.isEmpty() || intersects(user.getCohorts(), allowed);
        return ordersOk && valueOk && cohortOk;
    }

    private boolean intersects(Set<String> a, List<String> b) {
        for (String s : b) if (a.contains(s)) return true;
        return false;
    }
}
