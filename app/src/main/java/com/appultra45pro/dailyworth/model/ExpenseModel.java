package com.appultra45pro.dailyworth.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "expense_table")
public class ExpenseModel {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private double amount;
    private String category;
    private long datetime;

    public ExpenseModel(double amount, String category, long datetime) {
        this.amount = amount;
        this.category = category;
        this.datetime = datetime;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public long getDatetime() { return datetime; }
    public void setDatetime(long datetime) { this.datetime = datetime; }
}