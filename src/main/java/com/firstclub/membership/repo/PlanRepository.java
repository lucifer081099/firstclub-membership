package com.firstclub.membership.repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.firstclub.membership.model.Plan;

public interface PlanRepository extends MongoRepository<Plan, String> {}
