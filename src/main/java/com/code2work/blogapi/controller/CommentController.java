package com.code2work.blogapi.controller;

import com.code2work.blogapi.dto.CommentRequest;
import com.code2work.blogapi.entity.Comment;
import com.code2work.blogapi.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Yorum controller'ı (gönderiye bağlı iç içe kaynak).
 *  - GET /posts/{postId}/comments → herkese açık
 *  - POST /posts/{postId}/comments → giriş yapmış herkes (kural SecurityConfig'de)
 */
@RestController
@RequestMapping("/posts/{postId}/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping
    public List<Comment> getComments(@PathVariable Long postId) {
        // TODO 15: commentService.findByPost(postId) döndür.
        return List.of(); // TODO
    }

    @PostMapping
    public ResponseEntity<Comment> addComment(@PathVariable Long postId,
                                              @Valid @RequestBody CommentRequest request) {
        // TODO 16: commentService.addToPost(postId, request) → 201 (CREATED) dön.
        return ResponseEntity.status(HttpStatus.CREATED).body(null); // TODO
    }
}
