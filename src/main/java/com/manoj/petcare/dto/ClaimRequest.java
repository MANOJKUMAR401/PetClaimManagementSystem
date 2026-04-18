package com.manoj.petcare.dto;

// 👉 This class is used to RECEIVE data from client (Postman / UI)
public class ClaimRequest {

  
    private int amount;  // 👉 Claim amount (user input)
    private String description;// 👉 Description of claim (reason)

  // -------------------------------------------------GETTER AND SETTERS -------------------------------------------------
    public int getAmount() {
        return amount;
    }
    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}
