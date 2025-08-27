package com.firstclub.membership.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.firstclub.membership.model.Benefit;
import com.firstclub.membership.model.Money;
import com.firstclub.membership.model.Plan;
import com.firstclub.membership.model.Tier;
import com.firstclub.membership.repo.PlanRepository;
import com.firstclub.membership.repo.TierRepository;

@Component
@Profile("!test")
public class SeedDataLoader implements CommandLineRunner {

    private final PlanRepository planRepository;
    private final TierRepository tierRepository;

    public SeedDataLoader(PlanRepository planRepository, TierRepository tierRepository) {
        this.planRepository = planRepository;
        this.tierRepository = tierRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (planRepository.count() == 0) {
            planRepository.saveAll(List.of(
                new Plan("monthly", "Monthly", 30, new Money("INR", 14900), "Monthly plan"),
                new Plan("quarterly", "Quarterly", 90, new Money("INR", 39900), "Quarterly plan"),
                new Plan("yearly", "Yearly", 365, new Money("INR", 129900), "Yearly plan")
            ));
        }

        if (tierRepository.count() == 0) {
            Tier silver = new Tier("silver", "Silver", 1,
                Arrays.asList(new Benefit("FREE_DELIVERY", "Free delivery on eligible orders")),
                2, 200000L, null); // >=2 orders & >= 2000 INR in window

            Tier gold = new Tier("gold", "Gold", 2,
                Arrays.asList(
                    new Benefit("FREE_DELIVERY", "Free delivery on eligible orders"),
                    new Benefit("EXTRA_DISCOUNT", "Extra 5% on selected items")),
                4, 300000L, null); // >=4 orders & >= 3000 INR

            Tier platinum = new Tier("platinum", "Platinum", 3,
                Arrays.asList(
                    new Benefit("FREE_DELIVERY", "Free delivery on eligible orders"),
                    new Benefit("EXTRA_DISCOUNT", "Extra 10% on selected items"),
                    new Benefit("EARLY_ACCESS", "Early access to deals"),
                    new Benefit("PRIORITY_SUPPORT", "Priority support")),
                6, 500000L, Arrays.asList("VIP", "INFLUENCER")); // or in cohort

            tierRepository.saveAll(List.of(silver, gold, platinum));
        }
    }
}
