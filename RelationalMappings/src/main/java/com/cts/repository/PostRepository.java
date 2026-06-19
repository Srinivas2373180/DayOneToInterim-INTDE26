package com.cts.repository;

import com. cts.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PostRepository
        extends JpaRepository<Post, Long> {
}
