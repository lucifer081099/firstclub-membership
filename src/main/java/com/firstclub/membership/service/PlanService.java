package com.firstclub.membership.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.firstclub.membership.model.Plan;
import com.firstclub.membership.repo.PlanRepository;

@Service
public class PlanService {
    private final PlanRepository planRepository;

    public PlanService(PlanRepository planRepository) { this.planRepository = planRepository; }

    public List<Plan> listPlans() { return planRepository.findAll(); }
}
