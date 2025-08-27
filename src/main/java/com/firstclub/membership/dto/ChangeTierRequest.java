package com.firstclub.membership.dto;

import jakarta.validation.constraints.NotBlank;

public class ChangeTierRequest {
    @NotBlank
    private String targetTierId;

    public String getTargetTierId() { return targetTierId; }
    public void setTargetTierId(String targetTierId) { this.targetTierId = targetTierId; }
}
