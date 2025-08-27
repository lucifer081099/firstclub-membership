package com.firstclub.membership.model;

public class Benefit {
    private String code;     // e.g., FREE_DELIVERY, EXTRA_DISCOUNT
    private String details;  // e.g., "Free delivery on eligible orders", "Extra 5% on category X"

    public Benefit() {}
    public Benefit(String code, String details) { this.code = code; this.details = details; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
}
