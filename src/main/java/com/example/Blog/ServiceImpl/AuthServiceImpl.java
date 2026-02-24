package com.example.Blog.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Blog.Repo.BlogRepo;
import com.example.Blog.Repo.UserRepo;
import com.example.Blog.entity.Blog;
import com.example.Blog.entity.User;
import com.example.Blog.dto.RegisterRequest;


@Service
public class AuthServiceImpl {
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private BlogRepo blogRepo;
	
	public String login(String email, String password) {
		
		User user = userRepo.findByEmail(email)
				.orElseThrow(() -> new RuntimeException("User not found"));
		
		if (!user.getPassword().equals(password)) {
			throw new RuntimeException("Invalid password");
		}
		
		return "Login Successful";
		
	}
	
	public void register(RegisterRequest request) {

        // Check email already exists
        if (userRepo.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        // Fetch Department
        Blog blog = (Blog) blogRepo.findAll();
                
        // Convert DTO → Entity
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.getBlog();
        // Save to DB
        userRepo.save(user);
    }
	
}
