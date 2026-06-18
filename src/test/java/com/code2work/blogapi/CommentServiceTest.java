package com.code2work.blogapi;

import com.code2work.blogapi.dto.CommentRequest;
import com.code2work.blogapi.entity.Comment;
import com.code2work.blogapi.repository.CommentRepository;
import com.code2work.blogapi.service.CommentService;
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
@DisplayName("CommentService (Mockito) testleri")
class CommentServiceTest {

    @Mock private CommentRepository commentRepository;
    @InjectMocks private CommentService commentService;

    @Test
    @DisplayName("addToPost: yorumu doğru postId ile kaydeder")
    void addToPost_savesWithPostId() {
        when(commentRepository.save(any(Comment.class))).thenAnswer(i -> i.getArgument(0));
        CommentRequest req = new CommentRequest();
        req.setText("Güzel yazı"); req.setAuthorUsername("ali");
        Comment c = commentService.addToPost(7L, req);
        assertEquals(7L, c.getPostId());
        assertEquals("ali", c.getAuthorUsername());
        verify(commentRepository).save(any(Comment.class));
    }

    @Test
    @DisplayName("findByPost: gönderinin yorumları (türetilmiş sorgu)")
    void findByPost_filters() {
        when(commentRepository.findByPostId(7L)).thenReturn(List.of(new Comment(7L, "x", "ali")));
        List<Comment> r = commentService.findByPost(7L);
        assertEquals(1, r.size());
        verify(commentRepository).findByPostId(eq(7L));
    }
}
