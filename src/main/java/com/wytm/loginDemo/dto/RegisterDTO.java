package com.wytm.loginDemo.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class RegisterDTO {
	
	@NotEmpty(message = "Email is Required")
	private String email;
	
	@NotEmpty(message = "Password is Required")
	private String password;
	
	@NotEmpty(message = "Confirm Password is Required")
	private String confirmPassword;
}
