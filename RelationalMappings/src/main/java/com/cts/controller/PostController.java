package com.cts.controller;

import com. cts.dto.PostRequestDTO;
import com. cts.dto.PostResponseDTO;
import com. cts.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping
    public ResponseEntity<PostResponseDTO>
    createPost(@Valid @RequestBody PostRequestDTO dto) {

        return ResponseEntity.status(HttpStatus.CREATED).body(
                        postService.createPost(dto)
                );
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostResponseDTO>
    getPostById(@PathVariable Long id) {

        return ResponseEntity.ok(postService.getPostById(id)
        );
    }

    @GetMapping
    public ResponseEntity<List<PostResponseDTO>>
    getAllPosts() {

        return ResponseEntity.ok(postService.getAllPosts()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String>
    deletePost(@PathVariable Long id) {

        postService.deletePost(id);

        return ResponseEntity.ok("Post deleted successfully");
    }
}

