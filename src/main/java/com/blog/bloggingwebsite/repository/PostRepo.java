package com.blog.bloggingwebsite.repository;

import com.blog.bloggingwebsite.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepo extends JpaRepository<Post,Integer> {
}
