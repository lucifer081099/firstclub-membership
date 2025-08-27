package com.firstclub.membership.repo;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.firstclub.membership.model.Tier;

public interface TierRepository extends MongoRepository<Tier, String> {
    Optional<Tier> findByNameIgnoreCase(String name);
}
