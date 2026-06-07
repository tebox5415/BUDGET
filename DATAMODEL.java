package com.homebudget.app;

public class ExpenseItem {
    private String category;
    private String particulars;
    private double amount;
    private boolean isPaid;
    private String remarks;

    // Constructor
    public ExpenseItem(String category, String particulars, double amount, boolean isPaid, String remarks) {
        this.category = category;
        this.particulars = particulars;
        this.amount = amount;
        this.isPaid = isPaid;
        this.remarks = remarks;
    }

    // Getters and Setters
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getParticulars() { return particulars; }
    public void setParticulars(String particulars) { this.particulars = particulars; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public boolean isPaid() { return isPaid; }
    public void setPaid(boolean paid) { isPaid = paid; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}