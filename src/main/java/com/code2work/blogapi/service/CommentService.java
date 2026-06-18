package com.code2work.blogapi.service;

import com.code2work.blogapi.dto.CommentRequest;
import com.code2work.blogapi.entity.Comment;
import com.code2work.blogapi.repository.CommentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/** Yorum iş mantığı. */
@Service
public class CommentService {

    private final CommentRepository commentRepository;

    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    public Comment addToPost(Long postId, CommentRequest request) {
        // TODO 8: new Comment(postId, request.getText(), request.getAuthorUsername()) → save → döndür.
        return null; // TODO
    }

    public List<Comment> findByPost(Long postId) {
        // TODO 9: commentRepository.findByPostId(postId) döndür.
        return List.of(); // TODO
    }
}
