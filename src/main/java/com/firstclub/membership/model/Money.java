package com.firstclub.membership.model;

public class Money {
    private String currency;
    private long amount; // store as minor units (paise)

    public Money() {}
    public Money(String currency, long amount) { this.currency = currency; this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public long getAmount() { return amount; }
    public void setAmount(long amount) { this.amount = amount; }
}
