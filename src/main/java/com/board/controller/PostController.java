package com.board.controller;

import com.board.entity.Post;
import com.board.entity.Comment;
import com.board.repository.PostRepository;
import com.board.repository.CommentRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostRepository postRepository;
    private final CommentRepository commentRepository;

    public PostController(PostRepository postRepository, CommentRepository commentRepository) {
        this.postRepository = postRepository;
        this.commentRepository = commentRepository;
    }

    @GetMapping
    public ResponseEntity<List<Post>> getAllPosts() {
        return ResponseEntity.ok(postRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt")));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable @org.springframework.lang.NonNull Long id) {
        return postRepository.findById(id)
                .map(post -> {
                    post.incrementViews();
                    postRepository.save(post);
                    return ResponseEntity.ok(post);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Post> createPost(@RequestBody @org.springframework.lang.NonNull Post post) {
        return ResponseEntity.ok(postRepository.save(post));
    }

    @PostMapping("/{id}/comments")
    public ResponseEntity<Comment> addComment(@PathVariable @org.springframework.lang.NonNull Long id, @RequestBody Comment comment) {
        return postRepository.findById(id).map(post -> {
            comment.setPost(post);
            return ResponseEntity.ok(commentRepository.save(comment));
        }).orElse(ResponseEntity.notFound().build());
    }
}
