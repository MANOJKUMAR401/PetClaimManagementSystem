package com.manoj.petcare.Service; // idi package declaration

import java.util.List; // List use cheyadaniki

import org.springframework.beans.factory.annotation.Autowired; // dependency injection kosam
import org.springframework.stereotype.Service; // service layer ani mark cheyadaniki

import com.manoj.petcare.Repository.PetRepository; // pet repository import
import com.manoj.petcare.Repository.UserRepository; // user repository import
import com.manoj.petcare.entity.Pet; // Pet entity import
import com.manoj.petcare.entity.User; // User entity import
import com.manoj.petcare.exception.ResourceNotFoundException; // custom exception

@Service // idi service class ani Spring ki cheptundi
public class PetServiceImpl implements PetService { // implementation class
    
    @Autowired
    PetRepository petRepository; 
    
    @Autowired
    UserRepository userRepository;
    
    
  //----------------------------------------------------ADD PET---------------------------------------------------
    @Override
    public Pet addPet(Long userId, Pet pet) { 
        
        User user = userRepository.findById(userId) // user ni DB lo search chestunnam
                .orElseThrow(() -> new ResourceNotFoundException("User not found")); // dorakakapothe exception
        
        pet.setUser(user); // pet ni user tho link chestunnam (relationship set)
        
        return petRepository.save(pet); // pet ni DB lo save chestunnam
    }

    
  //----------------------------------------------------GET PETBY USERID----------------------------------------------------
    @Override
    public List<Pet> getPetByUserId(Long userId) { // user pets fetch method
        
        return petRepository.findByUserId(userId); // userId base chesi pets fetch chestundi
    }
}