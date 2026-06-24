package com.wytm.loginDemo.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.wytm.loginDemo.dto.LoginDTO;
import com.wytm.loginDemo.model.userBean;

@Repository
public class UserRepository {
	
	@Autowired
	JdbcTemplate jdbc;
	
	public boolean getUserByEmailandPassword(String email,String password) {
		
		 String sql = "SELECT COUNT(*) FROM user WHERE email = ? AND password = ?";
	     Integer count = jdbc.queryForObject(sql, Integer.class, email, password);
	     return count != null && count > 0;	
		
	}
	
	 public boolean getUserByEmail(String email) {
	        String sql = "SELECT COUNT(*) FROM user WHERE email = ?";
	        Integer count = jdbc.queryForObject(sql, Integer.class, email);
	        return count != null && count > 0;
	    }
	 
	 
	 public int saveUser(userBean user) {
	        String sql = "INSERT INTO user (email, password) VALUES (?, ?)";
	        return jdbc.update(sql, user.getEmail(), user.getPassword());
	    }

}
