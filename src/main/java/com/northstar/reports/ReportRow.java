package com.northstar.reports;

import java.math.BigDecimal;

public class ReportRow {
    private String customer;
    private BigDecimal amount;

    public ReportRow() {
    }

    public ReportRow(String customer, BigDecimal amount) {
        this.customer = customer;
        this.amount = amount;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
