package com.manoj.petcare.Service;

import java.util.List;

import com.manoj.petcare.entity.Pet;
//import com.manoj.petcare.entity.User;

public interface PetService {
	
     Pet  addPet( Long userId , Pet pet); //Add a new pet for a specific user
     List<Pet> getPetByUserId(Long userId);//Get all pets that belong to a specific user
	

    
}
