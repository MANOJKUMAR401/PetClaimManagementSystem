package com.manoj.petcare.controller; 

import java.util.List; 

import org.springframework.beans.factory.annotation.Autowired; // dependency injection kosam
import org.springframework.data.domain.Page; // pagination kosam Page class
import org.springframework.web.bind.annotation.GetMapping; // GET API kosam
import org.springframework.web.bind.annotation.PathVariable; // URL lo values tiskodaniki
import org.springframework.web.bind.annotation.PostMapping; // POST API kosam
import org.springframework.web.bind.annotation.PutMapping; // PUT API kosam
import org.springframework.web.bind.annotation.RequestBody; // request body ni object ga convert cheyadaniki
import org.springframework.web.bind.annotation.RequestMapping; // base URL set cheyadaniki
import org.springframework.web.bind.annotation.RequestParam; // query params tiskodaniki
import org.springframework.web.bind.annotation.RestController; // controller ani mark cheyadaniki

import com.manoj.petcare.Repository.ClaimRepository; // repository layer import
import com.manoj.petcare.Service.ClaimService; // service layer import
import com.manoj.petcare.dto.ClaimRequest; // request DTO
import com.manoj.petcare.dto.ClaimResponse; // response DTO
import com.manoj.petcare.entity.Claim; // Claim entity
import com.manoj.petcare.entity.ClaimStatus; // Claim status enum

import jakarta.validation.Valid; // validation kosam

@RestController 
@RequestMapping("/claims") 
public class ClaimController { 
	
	@Autowired // Spring automatically inject chestundi
	private ClaimRepository claimRepository; // DB operations kosam repository
	
	@Autowired // dependency injection
	private ClaimService claimService; // business logic kosam service
	
	
	
	//----------------------------------------------------CREATE CLAIM----------------------------------------------------
	
	@PostMapping("/pet/{petId}") 
	public ClaimResponse createClaim( @PathVariable Long petId, @RequestBody ClaimRequest request )
	{
	    return claimService.createClaim(petId, request); 
	}
	
	//----------------------------------------------------CLAIM RESPONSE----------------------------------------------------
	@GetMapping("/user/{userId}/search")
	public List<ClaimResponse> getClaims(@PathVariable Long userId, @RequestParam(required = false) ClaimStatus status, 
			@RequestParam(defaultValue = "0") int page, 
			@RequestParam(defaultValue = "10") int size)
    {
	    return claimService.getClaims(userId, status, page, size).getContent();
	}
	
	//----------------------------------------------------CLAIM RESPONSE BY ADMIN----------------------------------------------------
	@GetMapping("/admin/all") 
	public List<Claim> getAllClaims()
	{ 
	    return claimRepository.findAll(); 
	}
	
	//----------------------------------------------------CLAIM RESPONSE BY USER with paging ----------------------------------------------------
	@GetMapping("/user/{userId}/paged") // paginated claims API
	public Page<Claim> getClaims( // method start
	        @PathVariable Long userId, // user id tiskuntundi
	        @RequestParam int page, // page number
	        @RequestParam int size) { // page size

	    return claimService.getClaimsByUser(userId, page, size); // service call chestundi
	}
	
	//----------------------------------------------------APPROVAL CLAIM-----------------------------------------------------------
	@PutMapping("/admin/{claimId}/approve") // approve API
	public ClaimResponse approveClaim(@PathVariable Long claimId) { // claimId tiskuntundi
	    return claimService.approveClaim(claimId); // approve logic call chestundi
	}
	
	
	//----------------------------------------------------REJECT CLAIM-------------------------------------------------------------
	@PutMapping("/admin/{claimId}/reject") // reject API
	public ClaimResponse rejectClaim(@PathVariable Long claimId) { // claimId tiskuntundi
	    return claimService.rejectClaim(claimId); // reject logic call chestundi
	}

} 


// You passed petId = 1 // meeru petId = 1 pampinchaaru
// ✔ That pet belongs to userId = 2 // aa pet userId = 2 ki belong avutundi
// ✔ So response shows user 2 // kabatti response lo user 2 chupistundi