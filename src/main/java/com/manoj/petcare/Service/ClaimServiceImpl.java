package com.manoj.petcare.Service; 

import java.util.List; 

import org.springframework.beans.factory.annotation.Autowired; // dependency injection kosam
import org.springframework.data.domain.Pageable; // pagination interface
import org.springframework.data.domain.Page; // paginated result
import org.springframework.data.domain.PageRequest; // page create cheyadaniki
import org.springframework.stereotype.Service; // service layer ani mark cheyadaniki

import com.manoj.petcare.Repository.ClaimRepository; // claim repository
import com.manoj.petcare.Repository.PetRepository; // pet repository
import com.manoj.petcare.dto.ClaimRequest; // request DTO
import com.manoj.petcare.dto.ClaimResponse; // response DTO
import com.manoj.petcare.entity.Claim; // Claim entity
import com.manoj.petcare.entity.ClaimStatus; // status enum
import com.manoj.petcare.entity.Pet; // Pet entity
import com.manoj.petcare.exception.ResourceNotFoundException; // custom exception

@Service 
public class ClaimServiceImpl implements ClaimService { 

    @Autowired
    PetRepository petRepository; // pet DB operations kosam
    
    @Autowired
    ClaimRepository claimRepository; // claim DB operations kosam
    
   
    
    
  //----------------------------------------------------CREATE CLAIM-----------------------------------------------------------
    @Override
    public ClaimResponse createClaim(Long petId, ClaimRequest request) { 

        Pet pet = petRepository.findById(petId).orElseThrow(() -> new ResourceNotFoundException("Pet not found")); 
                
        boolean exists = claimRepository.existsByPetIdAndDescription( petId,request.getDescription() );
                

        if (exists)
        {  
        	throw new RuntimeException("Duplicate claim not allowed"); 
           
        }
        
        Claim claim = new Claim(); // new claim object create chestunnam

        claim.setAmount(request.getAmount()); 
        claim.setDescription(request.getDescription()); 
        claim.setPet(pet); 
        claim.setStatus(ClaimStatus.PENDING); 
       
        Claim saved = claimRepository.save(claim); 

        return new ClaimResponse( // response DTO return chestunnam
                saved.getId(),
                saved.getAmount(),
                saved.getDescription(),
                saved.getStatus().name()
        );
    }
    //----------------------------------------------------GET CLAIM BY USER-----------------------------------------------------------
    @Override
    public List<Claim> getClaim(Long userId) 
    { 
        return claimRepository.findByPetUserId(userId); 
    }
    
    //----------------------------------------------------GET CLAIM BY USER WITH PAGING----------------------------------------------------------- 
    public Page<Claim> getClaimsByUser(Long userId, int page, int size) // pagination method
    
    {
        Pageable pageable = PageRequest.of(page, size); // page + size set chestunnam
        return claimRepository.findByPetUserId(userId, pageable); // paginated result
    }
    
    
    //----------------------------------------------------APPROVE CLAIM----------------------------------------------------------- 
    
    //Claim PENDING lo lekapothe (APPROVED or REJECTED), malli process cheyyakudadhu
    
	@Override
	public ClaimResponse approveClaim(Long claimId) { 

	    Claim claim = claimRepository.findById(claimId).orElseThrow(() -> new ResourceNotFoundException("Claim not found"));
	           
        if (claim.getStatus() != ClaimStatus.PENDING) { 
	        throw new RuntimeException("Claim already processed"); // error
	    }

	    claim.setStatus(ClaimStatus.APPROVED); // status change

	    Claim updated = claimRepository.save(claim); // DB lo update

	    return new ClaimResponse( // DTO return
	            updated.getId(),
	            updated.getAmount(),
	            updated.getDescription(),
	            updated.getStatus().name()
	    );
	}
	
	//----------------------------------------------------REJECT CLAIM----------------------------------------------------------- 
	@Override
	public ClaimResponse rejectClaim(Long claimId) { 

	    Claim claim = claimRepository.findById(claimId) .orElseThrow(() -> new ResourceNotFoundException("Claim not found"));
	    
	    
	            // exception
       
	    if (claim.getStatus() != ClaimStatus.PENDING) { // already processed check
	        throw new RuntimeException("Claim already processed"); // error
	    }

	    claim.setStatus(ClaimStatus.REJECTED); 

	    Claim updated = claimRepository.save(claim); 

	    return new ClaimResponse( // DTO return
	            updated.getId(),
	            updated.getAmount(),
	            updated.getDescription(),
	            updated.getStatus().name()
	    );
	}
	
	
	//----------------------------------------------------GET CLAIMS PAGING----------------------------------------------------------- 
	@Override
	public Page<ClaimResponse> getClaims(Long userId, ClaimStatus status, int page, int size) { // filter + pagination

	    Pageable pageable = PageRequest.of(page, size); // page setup

	    Page<Claim> claims; // result variable

	    if (status != null) { // status filter unte
	        claims = claimRepository.findByPetUserIdAndStatus(userId, status, pageable); // filter + pagination
	    } else {
	        claims = claimRepository.findByPetUserId(userId, pageable); // only pagination
	    }

	    return claims.map(claim -> new ClaimResponse( // entity → DTO mapping
	            claim.getId(),
	            claim.getAmount(),
	            claim.getDescription(),
	            claim.getStatus().name()
	    ));
	}
}