package com.example.Blog.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PutExchange;

import com.example.Blog.Exception.ResourceNotFoundException;
import com.example.Blog.Repo.BlogRepo;
import com.example.Blog.Repo.UserRepo;
import com.example.Blog.entity.Blog;
import com.example.Blog.entity.User;



@RestController
@RequestMapping("/api/users")
public class UserController {
	
	@Autowired
	UserRepo userRepo;
	
	@Autowired
	BlogRepo blogRepo;
	
	
	@PostMapping
	public User createUser(@RequestBody User user) {
		Long BlogId = user.getBlog().getId();
		Blog blog = blogRepo.findById(BlogId)
				.orElseThrow(() -> new RuntimeException("blog not found"));
		user.setBlog(blog);
		return userRepo.save(user);
		
	}
	
	@GetMapping
	public List<User> list(@RequestParam(required = false) Long blogId){
		if(blogId == null) return userRepo.findAll();
		return userRepo.findAll()
				.stream()
				.filter(u -> u.getBlog().getId().equals(blogId))
				.toList();
	}
	
	@PutMapping("/{id}")
	public User update(@PathVariable Long id, @RequestBody User updated) {
		User user = userRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("user not found") );
		user.setFirstName(updated.getFirstName());
		user.setLastName(updated.getLastName());
		user.setBlog(updated.getBlog());
		
		return userRepo.save(user);
	}
	
}
