package com.code2work.blogapi.service;

import com.code2work.blogapi.dto.PostRequest;
import com.code2work.blogapi.entity.Post;
import com.code2work.blogapi.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/** Gönderi iş mantığı. */
@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public Post create(PostRequest request) {
        // TODO 4: new Post(title, content, authorUsername) → save → döndür.
        return null; // TODO
    }

    public List<Post> findAll() {
        // TODO 5: postRepository.findAll() döndür.
        return List.of(); // TODO
    }

    public List<Post> findByAuthor(String authorUsername) {
        // TODO 6: postRepository.findByAuthorUsername(authorUsername) döndür.
        return List.of(); // TODO
    }

    public void delete(Long id) {
        // TODO 7: postRepository.deleteById(id) çağır.
    }
}
