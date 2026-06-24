package com.wytm.loginDemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wytm.loginDemo.dto.LoginDTO;
import com.wytm.loginDemo.dto.RegisterDTO;
import com.wytm.loginDemo.model.userBean;
import com.wytm.loginDemo.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	UserRepository userRepo;
	
	public boolean authenticate(LoginDTO loginUser) {
		return userRepo.getUserByEmailandPassword(loginUser.getEmail(), loginUser.getPassword());
	}
	
	
	public boolean checkDuplicateEmail(RegisterDTO regUser) {
		
		return userRepo.getUserByEmail(regUser.getEmail());
		
	}

	public boolean register(RegisterDTO regUser) {
		
		if (checkDuplicateEmail(regUser)) {
			return false;
		}
		
		if( !regUser.getPassword().equals(regUser.getConfirmPassword()) ) {
			return false;
					
		}
		
		userBean user = new userBean();
		user.setEmail(regUser.getEmail());
		user.setPassword(regUser.getPassword());
		
		int i = userRepo.saveUser(user);
		
		return i>0;
		
	}
}
