package com.manoj.petcare.exception; // idi package declaration

public class ResourceNotFoundException extends RuntimeException { // custom exception class, RuntimeException ni extend chestundi
	
	 public ResourceNotFoundException(String message) { // constructor message tiskuntundi
	        super(message); // parent RuntimeException ki message pass chestundi
	    }
}



//Idi custom error
//👉 DB lo data lekapothe use chestam
//👉 Example:
//User not found
//Pet not found