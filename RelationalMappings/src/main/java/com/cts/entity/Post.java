package com.cts.entity;



import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "posts")
@Data
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long postId;

    private String title;

    private String content;

    @OneToMany(mappedBy = "post",cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<Comment> comments =
            new ArrayList<>();


    // Getters and Setters
}
