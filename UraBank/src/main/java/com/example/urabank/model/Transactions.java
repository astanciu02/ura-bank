package com.example.urabank.model;
import java.time.LocalDate;
import java.time.LocalDateTime;


public class Transactions {
    private LocalDateTime data;
    private String type;
    private double amount;
    private double balance;

    //constructor

    public Transactions(LocalDateTime data, String type, double amount, double balance)
    {
        this.data = data;
        this.type = type;
        this.amount = amount;
        this.balance = balance;
    }

    //getteri si setteri
    public LocalDateTime getData() {
        return data;
    }
    public void setData(LocalDateTime data) {
        this.data = data;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public double getAmount() {
        return amount;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override

    public String toString() {
        return "Transaction{" +
                "data=" + data +
                ", type='" + type + '\'' +
                ", amount=" + amount +
                ", balance=" + balance +
                '}';
    }

}
