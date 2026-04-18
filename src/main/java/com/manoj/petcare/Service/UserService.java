package com.manoj.petcare.Service;

import com.manoj.petcare.entity.User;

public interface UserService {
	
	
	public User register(User user);

    public User getUser(Long id);
    
    public User getUserByEmail(String email);
    
   public  User updateUser(Long id, User user);
    
     public void   deleteById(long id);
	
	
	

}
//Interface defines WHAT, implementation defines HOW.”
//Interface tells what to do, implementation tells how to do.
//In interface → methods are public by default