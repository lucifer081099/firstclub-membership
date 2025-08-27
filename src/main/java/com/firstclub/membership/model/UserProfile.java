package com.firstclub.membership.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("users")
public class UserProfile {
    @Id
    private Long id;
    private String name;
    private Set<String> cohorts = new HashSet<>();
    private List<OrderEvent> recentOrders = new ArrayList<>(); // bounded window maintained by service

    public static class OrderEvent {
        private Instant at;
        private long amountMinor; // paise

        public OrderEvent() {}
        public OrderEvent(Instant at, long amountMinor) { this.at = at; this.amountMinor = amountMinor; }
        public Instant getAt() { return at; }
        public void setAt(Instant at) { this.at = at; }
        public long getAmountMinor() { return amountMinor; }
        public void setAmountMinor(long amountMinor) { this.amountMinor = amountMinor; }
    }

    public UserProfile() {}
    public UserProfile(Long id, String name) { this.id = id; this.name = name; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Set<String> getCohorts() { return cohorts; }
    public void setCohorts(Set<String> cohorts) { this.cohorts = cohorts; }
    public List<OrderEvent> getRecentOrders() { return recentOrders; }
    public void setRecentOrders(List<OrderEvent> recentOrders) { this.recentOrders = recentOrders; }
}
