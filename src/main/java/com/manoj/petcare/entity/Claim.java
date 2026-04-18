package com.manoj.petcare.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;

@Entity
public class Claim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Min(1)
    private int amount;

    private String description;
    
    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private ClaimStatus status;
    
   

    @ManyToOne
    @JoinColumn(name = "pet_id")
    private Pet pet;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public Claim() {
    }

    public Claim(long id, int amount, String description, ClaimStatus status, Pet pet) {
        this.id = id;
        this.amount = amount;
        this.description = description;
        this.status = status;
        this.pet = pet;
    }

    public long getId() 
    { 
    	return id;
    }
    public void setId(long id) 
    { 
    	this.id = id; 
    }

    public int getAmount() { return amount; }
    public void setAmount(int amount) { this.amount = amount; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public ClaimStatus getStatus() { return status; }
    public void setStatus(ClaimStatus status) { this.status = status; }

    public Pet getPet() { return pet; }
    public void setPet(Pet pet) { this.pet = pet; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return "Claim [id=" + id + ", amount=" + amount + ", status=" + status + "]";
    }
}