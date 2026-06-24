package com.wytm.loginDemo.model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class userBean {
	
	private Integer userId;
	
	@NotEmpty(message = "Please Enter email")
	private String email;
	
	@NotEmpty(message = "Plese Enter Password")
	private String password;
	
	private String role;
	

}
