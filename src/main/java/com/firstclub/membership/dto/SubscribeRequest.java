package com.firstclub.membership.dto;

import jakarta.validation.constraints.NotBlank;

public class SubscribeRequest {
    @NotBlank
    private String planId;
    @NotBlank
    private String tierId;

    public String getPlanId() { return planId; }
    public void setPlanId(String planId) { this.planId = planId; }
    public String getTierId() { return tierId; }
    public void setTierId(String tierId) { this.tierId = tierId; }
}
