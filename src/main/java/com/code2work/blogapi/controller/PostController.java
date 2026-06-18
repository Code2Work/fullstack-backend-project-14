package com.code2work.blogapi.controller;

import com.code2work.blogapi.dto.PostRequest;
import com.code2work.blogapi.entity.Post;
import com.code2work.blogapi.service.PostService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Gönderi controller'ı (yetki kuralları SecurityConfig'de — ekstra kontrol yazma).
 *  - GET /posts, GET /posts/author/{username} → herkese açık
 *  - POST /posts, DELETE /posts/{id} → ADMIN
 */
@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public List<Post> getAll() {
        // TODO 11: postService.findAll() döndür.
        return List.of(); // TODO
    }

    @GetMapping("/author/{username}")
    public List<Post> getByAuthor(@PathVariable String username) {
        // TODO 12: postService.findByAuthor(username) döndür.
        return List.of(); // TODO
    }

    @PostMapping
    public ResponseEntity<Post> create(@Valid @RequestBody PostRequest request) {
        // TODO 13: postService.create(request) → 201 (CREATED) dön.
        return ResponseEntity.status(HttpStatus.CREATED).body(null); // TODO
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        // TODO 14: postService.delete(id) çağır, ResponseEntity.ok().build() (200) dön.
        return ResponseEntity.ok().build(); // TODO
    }
}
