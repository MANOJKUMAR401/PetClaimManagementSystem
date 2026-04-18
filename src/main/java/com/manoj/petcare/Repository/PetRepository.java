package com.manoj.petcare.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.manoj.petcare.entity.Pet;

public interface PetRepository extends JpaRepository<Pet, Long> {
	
	
     List<Pet>findByUserId( Long userId);  //Find all pets that belong to a given userId. and <Pet> means Pet type object

}
