package com.cts.service;

import com. cts.dto.PostRequestDTO;
import com. cts.dto.PostResponseDTO;

import java.util.List;
import com. cts.dto.CommentDTO;

import com. cts.entity.Comment;
import com. cts.entity.Post;
import com. cts.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostService
{
    private final PostRepository postRepository;


    public PostResponseDTO createPost(
            PostRequestDTO dto) {

        Post post = new Post();
        post.setTitle(dto.title());
        post.setContent(dto.content());

        List<Comment> comments =
                dto.comments()
                        .stream()
                        .map(commentDTO -> {

                            Comment comment =
                                    new Comment();

                            comment.setCommentText(
                                    commentDTO.commentText());

                            comment.setPost(post);

                            return comment;

                        })
                        .toList();

        post.setComments(comments);

        Post savedPost =
                postRepository.save(post);

        return mapToDTO(savedPost);
    }


    public PostResponseDTO getPostById(Long id) {

        Post post =
                postRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Post not found"));

        return mapToDTO(post);
    }


    public List<PostResponseDTO> getAllPosts() {

        return postRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }


    public void deletePost(Long id) {

        postRepository.deleteById(id);
    }

    private PostResponseDTO mapToDTO(
            Post post) {

        return new PostResponseDTO(

                post.getPostId(),

                post.getTitle(),

                post.getContent(),

                post.getComments()
                        .stream()
                        .map(Comment::getCommentText)
                        .toList()
        );
    }
}

