package com.manoj.petcare.Service; // idi package declaration

// It contains: // service layer responsibilities
// business logic // business rules ikkade untayi
// validations // validations ikkade chestaru
// decisions // decision making ikkade jarugutundi

import org.springframework.beans.factory.annotation.Autowired; // dependency injection kosam
import org.springframework.security.crypto.password.PasswordEncoder; // password encode cheyadaniki
import org.springframework.stereotype.Service; // service layer ani mark cheyadaniki

import com.manoj.petcare.Repository.UserRepository; // user repository import
import com.manoj.petcare.entity.User; // User entity import
import com.manoj.petcare.exception.ResourceNotFoundException; // custom exception

@Service // idi service class ani Spring ki cheptundi
public class UserServiceImpl implements UserService { // implementation class

    @Autowired
    public UserRepository userRepository; // DB operations kosam
    
    @Autowired
    private PasswordEncoder passwordEncoder; 
    
    
    
  //----------------------------------------------------REGISTER USER----------------------------------------------------
    @Override
    public User register(User user) { // user register method

        user.setPassword(passwordEncoder.encode(user.getPassword())); // plain password ni hash chestunnam

        return userRepository.save(user); 
    }
    
    
  //----------------------------------------------------GET USER----------------------------------------------------
    public User getUser(Long id) { 
        
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found")); // dorakakapothe exception
    }

  //----------------------------------------------------GET USERBYEMAIL ID----------------------------------------------------
    public User getUserByEmail(String email) { 
        
        return userRepository.findByEmail(email) 
                .orElseThrow(() -> new ResourceNotFoundException("Email not found")); // exception
    }

    
  //----------------------------------------------------DELETE BYID----------------------------------------------------
    @Override
    public void deleteById(long id) { 
        
        userRepository.deleteById(id);
    }
    
  //----------------------------------------------------UPDATE USER----------------------------------------------------
    @Override
    public User updateUser(Long id, User user) { 
        
        User existingUser = userRepository.findById(id) // mundu existing user check
                .orElseThrow(() -> new ResourceNotFoundException("User not found")); 
        
        existingUser.setEmail(user.getEmail()); 
        existingUser.setPassword(passwordEncoder.encode(user.getPassword())); //Plain password ni hash (encrypted form) lo convert chesi DB lo store chestunnav
        existingUser.setRole(user.getRole()); 

        return userRepository.save(existingUser); 
    }
}