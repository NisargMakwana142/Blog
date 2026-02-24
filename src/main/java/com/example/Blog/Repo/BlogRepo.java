package com.example.Blog.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Blog.entity.Blog;

public interface BlogRepo extends JpaRepository<Blog, Long>{

}
