package com.code2work.blogapi.repository;

import com.code2work.blogapi.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    /** Bir yazarın gönderileri (türetilmiş sorgu). */
    List<Post> findByAuthorUsername(String authorUsername);
}
