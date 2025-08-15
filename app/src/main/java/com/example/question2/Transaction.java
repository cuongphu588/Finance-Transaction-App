package com.example.question2;


public class Transaction {

    private int id;
    private Double amount;
    private String category;
    private String date;
    private String type;



    public Transaction() {
        this.amount = null;
        this.category = null;
        this.date = null;
        this.type = null;
    }

    public Transaction(int id, Double amount, String category, String date, String type) {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return category + " - " + date + " - " + type + ":" + amount + "$";
    }


}



