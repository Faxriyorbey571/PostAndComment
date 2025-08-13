package com.example.postandcomment.service;

import com.example.postandcomment.model.Comment;

import java.util.List;
import java.util.Optional;

public interface CommentService {
    List<Comment> findAll();
    Optional<Comment> findById(Long id);
    Comment save(Long postId, Comment comment);
    void deleteById(Long id);

    List<Comment> findByPostId(Long postId);
}
