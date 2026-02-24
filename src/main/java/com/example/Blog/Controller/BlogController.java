package com.example.Blog.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Blog.Repo.BlogRepo;
import com.example.Blog.entity.Blog;

@RestController
@RequestMapping("/blogs")
public class BlogController {
	
	@Autowired
	private BlogRepo blogRepo;
	
	@PostMapping
	public Blog create(@RequestBody Blog blog) {
		return blogRepo.save(blog);
	}
	
	@GetMapping
	public List<Blog> getAll() {
		return blogRepo.findAll();
	}
	
}
