package com.firstclub.membership.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.firstclub.membership.model.Plan;
import com.firstclub.membership.model.Tier;
import com.firstclub.membership.repo.PlanRepository;
import com.firstclub.membership.repo.TierRepository;

@RestController
@RequestMapping("/api")
public class PublicController {

    private final PlanRepository planRepository;
    private final TierRepository tierRepository;

    public PublicController(PlanRepository planRepository, TierRepository tierRepository) {
        this.planRepository = planRepository; this.tierRepository = tierRepository;
    }

    @GetMapping("/plans")
    public List<Plan> plans() { return planRepository.findAll(); }

    @GetMapping("/tiers")
    public List<Tier> tiers() { return tierRepository.findAll(); }
}
