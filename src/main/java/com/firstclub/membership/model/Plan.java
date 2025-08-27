package com.firstclub.membership.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("plans")
public class Plan {
    @Id
    private String id;
    private String name; // Monthly, Quarterly, Yearly
    private int durationDays; // 30, 90, 365 (approx)
    private Money price;
    private String description;

    public Plan() {}

    public Plan(String id, String name, int durationDays, Money price, String description) {
        this.id = id;
        this.name = name; this.durationDays = durationDays; this.price = price; this.description = description;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getDurationDays() { return durationDays; }
    public void setDurationDays(int durationDays) { this.durationDays = durationDays; }
    public Money getPrice() { return price; }
    public void setPrice(Money price) { this.price = price; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
