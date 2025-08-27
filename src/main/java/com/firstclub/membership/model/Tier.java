package com.firstclub.membership.model;

import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("tiers")
public class Tier {
    @Id
    private String id;
    private String name; // Silver, Gold, Platinum
    private int rank; // higher means better
    private List<Benefit> benefits;

    // Criteria
    private Integer minOrdersInWindow;        // e.g., more than X orders in last N days
    private Long minOrderValueInWindow;       // e.g., total >= amount (minor units)
    private List<String> allowedCohorts;      // e.g., ["VIP_TESTERS"]

    public Tier() {}

    public Tier(String id, String name, int rank, List<Benefit> benefits, Integer minOrdersInWindow, Long minOrderValueInWindow, List<String> allowedCohorts) {
        this.id = id;
        this.name = name; this.rank = rank; this.benefits = benefits;
        this.minOrdersInWindow = minOrdersInWindow; this.minOrderValueInWindow = minOrderValueInWindow; this.allowedCohorts = allowedCohorts;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getRank() { return rank; }
    public void setRank(int rank) { this.rank = rank; }
    public List<Benefit> getBenefits() { return benefits; }
    public void setBenefits(List<Benefit> benefits) { this.benefits = benefits; }
    public Integer getMinOrdersInWindow() { return minOrdersInWindow; }
    public void setMinOrdersInWindow(Integer minOrdersInWindow) { this.minOrdersInWindow = minOrdersInWindow; }
    public Long getMinOrderValueInWindow() { return minOrderValueInWindow; }
    public void setMinOrderValueInWindow(Long minOrderValueInWindow) { this.minOrderValueInWindow = minOrderValueInWindow; }
    public List<String> getAllowedCohorts() { return allowedCohorts; }
    public void setAllowedCohorts(List<String> allowedCohorts) { this.allowedCohorts = allowedCohorts; }
}
