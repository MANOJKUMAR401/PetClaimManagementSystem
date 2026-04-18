package com.manoj.petcare.Service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.manoj.petcare.dto.ClaimRequest;
import com.manoj.petcare.dto.ClaimResponse;
import com.manoj.petcare.entity.Claim;
import com.manoj.petcare.entity.ClaimStatus;

public interface ClaimService {
	
	
	ClaimResponse createClaim(Long petId, ClaimRequest request);// 👉 Now we use DTO instead of Entity
	
	public List<Claim> getClaim(Long userId);//Get all claims for a specific user
	
	Page<Claim> getClaimsByUser(Long userId, int page, int size); //just pagination”
	
	// 👉 Admin approves claim
	ClaimResponse approveClaim(Long claimId);

	// 👉 Admin rejects claim
	ClaimResponse rejectClaim(Long claimId);
	
	// 👉 search + pagination method
	Page<ClaimResponse> getClaims(Long userId, ClaimStatus status, int page, int size); //pagination + filter + clean response
	//I use pagination to handle large datasets efficiently and improve performance.I return metadata when frontend needs navigation control, and I use DTOs to avoid exposing sensitive data like passwords.
	
	 // current time set chestunnam

}
