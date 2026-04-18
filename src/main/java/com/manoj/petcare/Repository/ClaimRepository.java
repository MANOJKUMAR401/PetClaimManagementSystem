package com.manoj.petcare.Repository; // idi package declaration

import java.util.List; // List use cheyadaniki import

import org.springframework.data.domain.Page; // pagination kosam Page
import org.springframework.data.domain.Pageable; // pagination info kosam Pageable
import org.springframework.data.jpa.repository.JpaRepository; // JPA repository interface

import com.manoj.petcare.entity.Claim; // Claim entity import
import com.manoj.petcare.entity.ClaimStatus; // Claim status enum import

public interface ClaimRepository extends JpaRepository<Claim, Long> { // repository interface, Claim entity ki
	
    List<Claim> findByPetName(String name); // pet name base chesi claims fetch chestundi
    
    List<Claim> findByPetUserId(Long userId); // userId base chesi, aa user pets ki unna claims anni fetch chestundi
    
    //Dashboard (user total claims) // dashboard lo use cheyadaniki
    
    List<Claim> findByPetId(Long petId); // petId base chesi claims fetch chestundi
    
    Page<Claim> findByPetUserId(Long userId, Pageable pageable); // pagination tho user claims fetch chestundi
    
    boolean existsByPetIdAndDescription(Long petId, String description); // duplicate claim unda ani check chestundi
    
    List<Claim> findByStatus(ClaimStatus status); // status base chesi claims filter chestundi

    Page<Claim> findByPetUserIdAndStatus(Long userId, ClaimStatus status, Pageable pageable); // user + status + pagination tho fetch chestundi
}









