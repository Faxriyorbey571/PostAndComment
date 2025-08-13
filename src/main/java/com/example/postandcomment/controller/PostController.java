package com.example.postandcomment.controller;

import com.example.postandcomment.model.Comment;
import com.example.postandcomment.model.Post;
import com.example.postandcomment.service.CommentService;
import com.example.postandcomment.service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {
    private final PostService postService;
    private final CommentService commentService;

    public PostController(PostService postService, CommentService commentService) {
        this.postService = postService;
        this.commentService = commentService;
    }

    @GetMapping
    public List<Post> getAllPosts() {
        return postService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable Long id) {
        return postService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Post createPost(@RequestBody Post post) {
        return postService.save(post);
    }

    @PostMapping("/{postId}/comments")
    public ResponseEntity<Comment> addComment(@PathVariable Long postId, @RequestBody Comment comment) {
        return postService.findById(postId).map(post -> {
            comment.setPost(post);
            Comment savedComment = commentService.save(postId, comment);
            return ResponseEntity.ok(savedComment);
        }).orElse(ResponseEntity.notFound().build());
    }

    // Mana shu endpoint bilan postga tegishli commentlarni olamiz
    @GetMapping("/{postId}/comments")
    public ResponseEntity<List<Comment>> getCommentsByPostId(@PathVariable Long postId) {
        return postService.findById(postId).map(post -> {
            List<Comment> comments = post.getComments();
            return ResponseEntity.ok(comments);
        }).orElse(ResponseEntity.notFound().build());
    }
}
