package com.manoj.petcare.config; // mana project lo config package

import org.springframework.context.annotation.Bean; // Bean create cheyadaniki
import org.springframework.context.annotation.Configuration; // config class ani mark cheyadaniki
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // BCrypt encoder class
import org.springframework.security.crypto.password.PasswordEncoder; // interface

@Configuration 
public class SecurityBeansConfig {

    @Bean //Create this object and store it in the Spring container (IOC container)   
    public PasswordEncoder passwordEncoder()// password encoder method
    { 
        return new BCryptPasswordEncoder(); // BCrypt encoder object return chestunnam ....Use BCrypt logic for password checking
    }
}





