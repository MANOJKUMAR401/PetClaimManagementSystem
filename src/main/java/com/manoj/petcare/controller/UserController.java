package com.manoj.petcare.controller; // idi package declaration

import org.springframework.beans.factory.annotation.Autowired; // dependency injection kosam
import org.springframework.security.crypto.password.PasswordEncoder; // password encode/compare kosam
import org.springframework.web.bind.annotation.GetMapping; // GET API kosam
import org.springframework.web.bind.annotation.PathVariable; // URL nundi values tiskodaniki
import org.springframework.web.bind.annotation.PostMapping; // POST API kosam
import org.springframework.web.bind.annotation.PutMapping; // PUT API kosam
import org.springframework.web.bind.annotation.RequestBody; // JSON ni object ga convert cheyadaniki
import org.springframework.web.bind.annotation.RequestMapping; // base URL set cheyadaniki
import org.springframework.web.bind.annotation.RestController; // REST controller ani mark cheyadaniki

import com.manoj.petcare.Repository.UserRepository; // repository layer import
import com.manoj.petcare.Service.UserService; // service layer import
import com.manoj.petcare.entity.User; // User entity import
import com.manoj.petcare.security.JwtUtil; // JWT utility class import

import jakarta.validation.Valid; // validation kosam


@RestController // idi REST controller ani indicate chestundi
@RequestMapping("/users") // base URL /users
public class UserController { // controller class start
	
	@Autowired // Spring automatically inject chestundi
	public UserService userService; // business logic kosam service
	
	@Autowired // Spring dependency inject chestundi
	private PasswordEncoder passwordEncoder; // password compare cheyadaniki
	
	
	
	//----------------------------------------------------REGISTER USER----------------------------------------------------
	@PostMapping // POST API /users
    public User register(@Valid @RequestBody User user) // request body nundi user object create chestundi
	{ 
        return userService.register(user); // service method call chestundi
    }

	
	//----------------------------------------------------GET USER---------------------------------------------------
	@GetMapping("/{id}") // GET API /users/{id}
    public User getUser(@PathVariable Long id ) // URL nundi id tiskuntundi
	{ 
        return userService.getUser(id); // service call chestundi
    }
	
	
	//----------------------------------------------------UPDATE USER----------------------------------------------------
	@PutMapping("/{id}") // PUT API /users/{id}
    public User update(@PathVariable Long id, @RequestBody User user) // user details update cheyadaniki
	{ 
        return userService.updateUser(id,user); // service method call chestundi
    }
	
	
	//--------------------------------------------------------LOGIN/JWT GENERATION----------------------------- // JWT related APIs start
	@Autowired 
	private JwtUtil jwtUtil; // token generate cheyadaniki
	
	@Autowired
	private UserRepository userRepository; // direct DB access (better service use cheyyali)
	
	@PostMapping("/login")
	public String login(@RequestBody User user) { // request body nundi user object vastundi

	    User dbUser = userRepository.findByEmail(user.getEmail()).orElse(null); // DB nundi email base chesi user fetch chestunnam

	    if (dbUser != null && passwordEncoder.matches(user.getPassword(), dbUser.getPassword())) { // user exist and password match ayithe
	        
	        return jwtUtil.generateToken(user.getEmail()); // JWT token generate chestundi
	    }

	    return "Invalid credentials"; // wrong email or password
	}
	
} 