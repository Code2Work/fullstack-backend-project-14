package com.code2work.blogapi;

import com.code2work.blogapi.dto.PostRequest;
import com.code2work.blogapi.entity.Post;
import com.code2work.blogapi.repository.PostRepository;
import com.code2work.blogapi.service.PostService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("PostService (Mockito) testleri")
class PostServiceTest {

    @Mock private PostRepository postRepository;
    @InjectMocks private PostService postService;

    private PostRequest req(String t, String c, String a) {
        PostRequest r = new PostRequest();
        r.setTitle(t); r.setContent(c); r.setAuthorUsername(a);
        return r;
    }

    @Test
    @DisplayName("create: gönderiyi kaydeder")
    void create_savesPost() {
        when(postRepository.save(any(Post.class))).thenAnswer(i -> i.getArgument(0));
        Post p = postService.create(req("Başlık", "İçerik", "admin"));
        assertEquals("Başlık", p.getTitle());
        assertEquals("admin", p.getAuthorUsername());
        verify(postRepository).save(any(Post.class));
    }

    @Test
    @DisplayName("findAll: tüm gönderiler")
    void findAll_returnsAll() {
        when(postRepository.findAll()).thenReturn(List.of(
                new Post("A", "x", "admin"), new Post("B", "y", "admin")));
        assertEquals(2, postService.findAll().size());
    }

    @Test
    @DisplayName("findByAuthor: yazara göre türetilmiş sorgu")
    void findByAuthor_filters() {
        when(postRepository.findByAuthorUsername("admin")).thenReturn(List.of(new Post("A", "x", "admin")));
        List<Post> r = postService.findByAuthor("admin");
        assertEquals(1, r.size());
        verify(postRepository).findByAuthorUsername(eq("admin"));
    }

    @Test
    @DisplayName("delete: repository.deleteById çağrılır")
    void delete_callsRepo() {
        postService.delete(5L);
        verify(postRepository).deleteById(5L);
    }
}
