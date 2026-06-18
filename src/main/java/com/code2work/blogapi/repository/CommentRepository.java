package com.code2work.blogapi.repository;

import com.code2work.blogapi.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    /** Bir gönderinin yorumları (türetilmiş sorgu). */
    List<Comment> findByPostId(Long postId);
}
