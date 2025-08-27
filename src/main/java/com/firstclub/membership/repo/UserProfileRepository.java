package com.firstclub.membership.repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.firstclub.membership.model.UserProfile;

public interface UserProfileRepository extends MongoRepository<UserProfile, Long> {}
