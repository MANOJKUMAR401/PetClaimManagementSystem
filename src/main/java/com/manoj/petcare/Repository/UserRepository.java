package com.manoj.petcare.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.manoj.petcare.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
	Optional <User>findByEmail(String email); //Optional contains a User object (if present)
	
	//Either I have a User object OR I have nothing (null-safe way)
	//Then you get NullPointerException risk
	//Optional is a final class in java.util package used to avoid null checks by representing optional values.
	
	

}
