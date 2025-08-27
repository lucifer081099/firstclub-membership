package com.firstclub.membership.repo;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.firstclub.membership.model.Membership;

public interface MembershipRepository extends MongoRepository<Membership, String> {
    Optional<Membership> findByUserIdAndStatus(Long userId, com.firstclub.membership.model.MembershipStatus status);
}
