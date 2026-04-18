
//Entity = full family details
//DTO = just Aadhaar card info
//Even if fields are similar, I use DTO to decouple database structure from API response and to control what data is exposed.

package com.manoj.petcare.dto;

// 👉 This class is used to SEND data back to client
public class ClaimResponse {

    
    private Long id;
    private int amount;
    private String description;
    private String status;        // 👉 Claim status (PENDING / APPROVED / REJECTED)

    // 👉 Constructor (object create cheyadaniki)
    public ClaimResponse(Long id, int amount, String description, String status) {
        this.id = id;
        this.amount = amount;
        this.description = description;
        this.status = status;
    }
    // 👉 Getters (client ki values pampadaniki)
    public Long getId() {
        return id;
    }

    public int getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }
}