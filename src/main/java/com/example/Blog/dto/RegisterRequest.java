package com.example.Blog.dto;

import jakarta.validation.constraints.*;
import lombok.Data;


@Data
public class RegisterRequest {
	
	@Email
	@NotBlank
	private String email;
	
	@Size(min = 6)
	private String password;
	
	@NotBlank
	private String firstName;
	
	@NotBlank
	private String lastName;
	
	
}
