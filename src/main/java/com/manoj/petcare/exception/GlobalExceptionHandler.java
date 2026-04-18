package com.manoj.petcare.exception; // idi package declaration

import java.time.LocalDateTime; // timestamp kosam
import java.util.HashMap; // map create cheyadaniki
import java.util.Map; // map interface

import org.springframework.http.HttpStatus; // HTTP status codes kosam
import org.springframework.http.ResponseEntity; // full response control kosam
import org.springframework.web.bind.MethodArgumentNotValidException; // validation errors kosam
import org.springframework.web.bind.annotation.ExceptionHandler; // exception handle cheyadaniki
import org.springframework.web.bind.annotation.RestControllerAdvice; // global exception handler

@RestControllerAdvice // central ga anni exceptions ni handle chestundi
public class GlobalExceptionHandler { 

    // -------------------- Resource Not Found --------------------
    @ExceptionHandler(ResourceNotFoundException.class) // ee exception vachinappudu trigger avutundi
    public ResponseEntity<Map<String, Object>> handleResourceNotFound(ResourceNotFoundException ex) { // response entity return chestundi
        
        Map<String, Object> error = new HashMap<>(); // map create chestunnam
        error.put("timestamp", LocalDateTime.now()); // current time add chestunnam
        error.put("status", HttpStatus.NOT_FOUND.value()); // status code 404
        error.put("error", "Resource Not Found"); // error type
        error.put("message", ex.getMessage()); // actual message
        
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND); // response return chestunnam
    }

    // -------------------- Validation Errors --------------------
    @ExceptionHandler(MethodArgumentNotValidException.class) // validation fail aithe
    public ResponseEntity<Map<String, Object>> handleValidationErrors(MethodArgumentNotValidException ex) { // method start
        
        Map<String, Object> error = new HashMap<>(); // map create
        Map<String, String> fieldErrors = new HashMap<>(); // field errors store cheyadaniki
        ex.getBindingResult().getFieldErrors().forEach(err -> fieldErrors.put(err.getField(), err.getDefaultMessage()) );// anni field errors iterate chestundi and field name + message add chestundi
        error.put("timestamp", LocalDateTime.now()); // time add
        error.put("status", HttpStatus.BAD_REQUEST.value()); // 400 status
        error.put("error", "Validation Failed"); // error type
        error.put("messages", fieldErrors); // field-wise errors
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST); // response return
    }
    
    // -------------------- Generic Exception --------------------
    @ExceptionHandler(Exception.class) // any unknown exception kosam
    public ResponseEntity<Map<String, Object>> handleGenericException(Exception ex) { // method start
        
        Map<String, Object> error = new HashMap<>(); // map create
        error.put("timestamp", LocalDateTime.now()); // time add
        error.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value()); // 500 status
        error.put("error", "Internal Server Error"); // error type
        error.put("message", ex.getMessage()); // exception message
        
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR); // response return
    }
}


//App lo ekkada error vachina
//👉 ikkade handle avutundi
//👉 Controller lo try-catch avasaram ledu




//Full Flow (Understand THIS)
//Client → API call (GET /users/10)
//Service → DB check
//If not found ❌
//→ throw exception
//Global handler catches it
//Response → "User not found"
//🧠 Telugu + English Clarity
//👉 orElseThrow() ante:
//➡️ “data lekunte error throw chey”
//👉 @RestControllerAdvice ante:
//➡️ “central error handling place”
//🚨 Interview Gold Point
//👉 Why not use orElse(null)?
//👉 Answer:
//Null → leads to NullPointerException
//Not clean
//Not production-safe