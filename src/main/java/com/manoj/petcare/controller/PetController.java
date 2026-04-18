package com.manoj.petcare.controller; // idi package declaration
/*Add more API if needed */
import java.util.List; // List use cheyadaniki import

import org.springframework.beans.factory.annotation.Autowired; // dependency injection kosam
import org.springframework.web.bind.annotation.GetMapping; // GET API kosam
import org.springframework.web.bind.annotation.PathVariable; // URL values tiskodaniki
import org.springframework.web.bind.annotation.PostMapping; // POST API kosam
import org.springframework.web.bind.annotation.RequestBody; // request body ni object ga convert cheyadaniki
import org.springframework.web.bind.annotation.RequestMapping; // base URL set cheyadaniki
import org.springframework.web.bind.annotation.RestController; // REST controller ani mark cheyadaniki
import com.manoj.petcare.Service.PetService; // service layer import
import com.manoj.petcare.entity.Pet; // Pet entity import
import jakarta.validation.Valid; // validation kosam



@RestController // idi REST controller ani indicate chestundi
@RequestMapping("/pets") // base URL /pets
public class PetController { // controller class start
	
	@Autowired // Spring automatically inject chestundi
	PetService petService; // business logic kosam service
	
	//----------------------------------------------------ADD PET ----------------------------------------------------
	@PostMapping("/user/{userId}") // POST API /pets/user/{userId}
	public Pet addPet(@Valid @PathVariable Long userId, @RequestBody Pet pet) // pet add method
	{
		return petService.addPet(userId, pet); // service method call chestundi
		
	}
	//----------------------------------------------------GET PETBY USERID---------------------------------------------------
	@GetMapping("/user/{userId}") // GET API /pets/user/{userId}
	public List<Pet> getPetByUserId(@PathVariable Long userId) // userId tho pets fetch chestundi
	{
		return petService.getPetByUserId(userId); // service call chestundi
		
	}
	}

