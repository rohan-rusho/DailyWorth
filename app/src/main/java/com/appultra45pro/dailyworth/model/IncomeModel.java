package com.appultra45pro.dailyworth.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "income_table")
public class IncomeModel {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private double amount;
    private String source;
    private long datetime;

    public IncomeModel(double amount, String source, long datetime) {
        this.amount = amount;
        this.source = source;
        this.datetime = datetime;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
    public long getDatetime() { return datetime; }
    public void setDatetime(long datetime) { this.datetime = datetime; }
}