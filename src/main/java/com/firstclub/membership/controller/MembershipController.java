package com.firstclub.membership.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.firstclub.membership.dto.ApiResponse;
import com.firstclub.membership.dto.ChangeTierRequest;
import com.firstclub.membership.dto.SubscribeRequest;
import com.firstclub.membership.model.Membership;
import com.firstclub.membership.model.UserProfile;
import com.firstclub.membership.service.MembershipService;
import com.firstclub.membership.repo.UserProfileRepository;

@RestController
@RequestMapping("/api/users/{userId}")
public class MembershipController {

    private final MembershipService membershipService;
    private final UserProfileRepository userRepository;

    public MembershipController(MembershipService membershipService, UserProfileRepository userRepository) {
        this.membershipService = membershipService; this.userRepository = userRepository;
    }

    @GetMapping("/membership")
    public ResponseEntity<?> current(@PathVariable("userId") Long userId) {
        return membershipService.getActiveMembership(userId)
            .<ResponseEntity<?>>map(m -> ResponseEntity.ok(ApiResponse.ok("Active membership", m)))
            .orElse(ResponseEntity.ok(ApiResponse.ok("No active membership", null)));
    }

    @PostMapping("/subscribe")
    public ApiResponse<Membership> subscribe(@PathVariable("userId") Long userId, @RequestBody @Validated SubscribeRequest req) {
        Membership m = membershipService.subscribe(userId, req);
        return ApiResponse.ok("Subscribed", m);
    }

    @PostMapping("/cancel")
    public ApiResponse<Membership> cancel(@PathVariable("userId") Long userId) {
        Membership m = membershipService.cancel(userId);
        return ApiResponse.ok("Canceled", m);
    }

    @PostMapping("/upgrade")
    public ApiResponse<Membership> upgrade(@PathVariable("userId") Long userId, @RequestBody @Validated ChangeTierRequest req) {
        Membership m = membershipService.upgradeTier(userId, req);
        return ApiResponse.ok("Tier upgraded", m);
    }

    @PostMapping("/downgrade")
    public ApiResponse<Membership> downgrade(@PathVariable("userId") Long userId, @RequestBody @Validated ChangeTierRequest req) {
        Membership m = membershipService.downgradeTier(userId, req);
        return ApiResponse.ok("Tier downgraded", m);
    }

    @PostMapping("/track-order")
    public ApiResponse<UserProfile> trackOrder(@PathVariable("userId") Long userId, @RequestParam("amountMinor") long amountMinor) {
        UserProfile u = membershipService.trackOrder(userId, amountMinor);
        return ApiResponse.ok("Order tracked", u);
    }
}
