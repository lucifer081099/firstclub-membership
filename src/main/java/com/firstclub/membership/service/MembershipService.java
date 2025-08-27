package com.firstclub.membership.service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.firstclub.membership.dto.ChangeTierRequest;
import com.firstclub.membership.dto.SubscribeRequest;
import com.firstclub.membership.model.Membership;
import com.firstclub.membership.model.MembershipStatus;
import com.firstclub.membership.model.Plan;
import com.firstclub.membership.model.Tier;
import com.firstclub.membership.model.UserProfile;
import com.firstclub.membership.repo.MembershipRepository;
import com.firstclub.membership.repo.PlanRepository;
import com.firstclub.membership.repo.TierRepository;
import com.firstclub.membership.repo.UserProfileRepository;

@Service
public class MembershipService {

    private final MembershipRepository membershipRepository;
    private final PlanRepository planRepository;
    private final TierRepository tierRepository;
    private final UserProfileRepository userRepository;
    private final TierRuleEngine ruleEngine;

    public MembershipService(MembershipRepository membershipRepository, PlanRepository planRepository, TierRepository tierRepository, UserProfileRepository userRepository, TierRuleEngine ruleEngine) {
        this.membershipRepository = membershipRepository;
        this.planRepository = planRepository;
        this.tierRepository = tierRepository;
        this.userRepository = userRepository;
        this.ruleEngine = ruleEngine;
    }

    public Optional<Membership> getActiveMembership(Long userId) {
        return membershipRepository.findByUserIdAndStatus(userId, MembershipStatus.ACTIVE);         
    }

    @Transactional
    public Membership subscribe(Long userId, SubscribeRequest req) {
        Plan plan = planRepository.findById(req.getPlanId()).orElseThrow(() -> new NoSuchElementException("Plan not found"));
        Tier tier = tierRepository.findById(req.getTierId()).orElseThrow(() -> new NoSuchElementException("Tier not found"));
        membershipRepository.findByUserIdAndStatus(userId, MembershipStatus.ACTIVE).ifPresent(m -> {
            throw new IllegalStateException("User already has an active membership");
        });

        Membership m = new Membership();
        m.setUserId(userId);
        m.setPlanId(plan.getId());
        m.setTierId(tier.getId());
        Instant now = Instant.now();
        m.setStartAt(now);
        m.setEndAt(now.plus(plan.getDurationDays(), ChronoUnit.DAYS));
        m.getNotes().add("Subscribed to " + plan.getName() + " with tier " + tier.getName());
        return membershipRepository.save(m);
    }

    @Transactional
    public Membership cancel(Long userId) {
        Membership m = membershipRepository.findByUserIdAndStatus(userId, MembershipStatus.ACTIVE)
            .orElseThrow(() -> new NoSuchElementException("No active membership"));
        m.setStatus(MembershipStatus.CANCELED);
        m.getNotes().add("Canceled at " + Instant.now());
        return membershipRepository.save(m);
    }

    @Transactional
    public Membership upgradeTier(Long userId, ChangeTierRequest req) {
        Membership m = membershipRepository.findByUserIdAndStatus(userId, MembershipStatus.ACTIVE)
            .orElseThrow(() -> new NoSuchElementException("No active membership"));

        Tier currentTier = tierRepository.findById(m.getTierId())
            .orElseThrow(() -> new IllegalStateException("Current tier data is missing or corrupt"));
        
        Tier targetTier = tierRepository.findById(req.getTargetTierId())
            .orElseThrow(() -> new NoSuchElementException("Target tier not found"));

        if (targetTier.getRank() <= currentTier.getRank()) {
            throw new IllegalStateException("Target tier is not an upgrade. Current: " + currentTier.getName() + ", Target: " + targetTier.getName());
        }
        
        return performTierChange(m, targetTier, "upgraded");
    }

    @Transactional
    public Membership downgradeTier(Long userId, ChangeTierRequest req) {
        Membership m = membershipRepository.findByUserIdAndStatus(userId, MembershipStatus.ACTIVE)
            .orElseThrow(() -> new NoSuchElementException("No active membership"));

        Tier currentTier = tierRepository.findById(m.getTierId())
            .orElseThrow(() -> new IllegalStateException("Current tier data is missing or corrupt"));

        Tier targetTier = tierRepository.findById(req.getTargetTierId())
            .orElseThrow(() -> new NoSuchElementException("Target tier not found"));

        if (targetTier.getRank() >= currentTier.getRank()) {
            throw new IllegalStateException("Target tier is not a downgrade. Current: " + currentTier.getName() + ", Target: " + targetTier.getName());
        }

        return performTierChange(m, targetTier, "downgraded");
    }

    private Membership performTierChange(Membership membership, Tier targetTier, String action) {
        membership.setTierId(targetTier.getId());
        membership.getNotes().add("Tier " + action + " to " + targetTier.getName() + " at " + Instant.now());
        try {
            return membershipRepository.save(membership);
        } catch (OptimisticLockingFailureException e) {
            throw new IllegalStateException("Concurrent update detected. Please retry.");
        }
    }

    public UserProfile trackOrder(Long userId, long amountMinor) {
        UserProfile user = userRepository.findById(userId).orElse(new UserProfile(userId, "User " + userId));
        // Maintain bounded recent orders (keep last 200)
        var orders = user.getRecentOrders();
        orders.add(new UserProfile.OrderEvent(Instant.now(), amountMinor));
        while (orders.size() > 200) orders.remove(0);
        userRepository.save(user);
        return user;
    }

    public Tier evaluateBestTier(UserProfile user) {
        // Choose the highest ranked tier that the user qualifies for
        return tierRepository.findAll().stream()
            .filter(t -> ruleEngine.qualifies(user, t))
            .sorted((a,b) -> Integer.compare(b.getRank(), a.getRank()))
            .findFirst()
            .orElse(null);
    }
}
