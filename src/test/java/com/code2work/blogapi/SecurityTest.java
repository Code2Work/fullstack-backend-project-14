package com.code2work.blogapi;

import com.code2work.blogapi.entity.Comment;
import com.code2work.blogapi.entity.Post;
import com.code2work.blogapi.repository.CommentRepository;
import com.code2work.blogapi.repository.PostRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Güvenlik + yetki testleri — gerçek SecurityFilterChain ile MockMvc.
 * ADMIN gönderi yazar/siler; MEMBER yorum yapar; okuma herkese açık.
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@DisplayName("Güvenlik (MockMvc) testleri")
class SecurityTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private PostRepository postRepository;
    @Autowired private CommentRepository commentRepository;

    private Long seededPostId;

    private static final String POST_JSON =
            "{\"title\":\"Yeni Yazı\",\"content\":\"İçerik buraya\",\"authorUsername\":\"admin\"}";
    private static final String COMMENT_JSON =
            "{\"text\":\"Harika yazı\",\"authorUsername\":\"ali\"}";

    @BeforeEach
    void seed() {
        Post p = postRepository.save(new Post("İlk Yazı", "Merhaba", "admin"));
        seededPostId = p.getId();
        commentRepository.save(new Comment(seededPostId, "ilk yorum", "ali"));
        commentRepository.save(new Comment(seededPostId, "ikinci yorum", "veli"));
    }

    // ---- okuma (herkese açık) ----
    @Test
    @DisplayName("GET /posts → herkese açık (200)")
    void getPosts_public() throws Exception {
        mockMvc.perform(get("/posts")).andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    @DisplayName("GET /posts/author/admin → yazara göre (path variable + türetilmiş sorgu)")
    void getByAuthor_public() throws Exception {
        mockMvc.perform(get("/posts/author/admin")).andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].authorUsername").value("admin"));
    }

    @Test
    @DisplayName("GET /posts/{id}/comments → herkese açık")
    void getComments_public() throws Exception {
        mockMvc.perform(get("/posts/" + seededPostId + "/comments")).andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    // ---- gönderi yazma (ADMIN) ----
    @Test
    @DisplayName("POST /posts → kimlik yoksa 401")
    void postPost_noAuth_401() throws Exception {
        mockMvc.perform(post("/posts").contentType(MediaType.APPLICATION_JSON).content(POST_JSON))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "MEMBER")
    @DisplayName("POST /posts → MEMBER yazamaz, 403")
    void postPost_member_403() throws Exception {
        mockMvc.perform(post("/posts").contentType(MediaType.APPLICATION_JSON).content(POST_JSON))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /posts → ADMIN ile 201")
    void postPost_admin_201() throws Exception {
        mockMvc.perform(post("/posts").contentType(MediaType.APPLICATION_JSON).content(POST_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.title").value("Yeni Yazı"));
    }

    // ---- gönderi silme (ADMIN) ----
    @Test
    @WithMockUser(roles = "MEMBER")
    @DisplayName("DELETE /posts/{id} → MEMBER silemez, 403")
    void deletePost_member_403() throws Exception {
        mockMvc.perform(delete("/posts/" + seededPostId))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /posts/{id} → ADMIN ile 200")
    void deletePost_admin_200() throws Exception {
        mockMvc.perform(delete("/posts/" + seededPostId))
                .andExpect(status().isOk());
    }

    // ---- yorum yazma (giriş yapan herkes) ----
    @Test
    @DisplayName("POST /posts/{id}/comments → kimlik yoksa 401")
    void postComment_noAuth_401() throws Exception {
        mockMvc.perform(post("/posts/" + seededPostId + "/comments")
                        .contentType(MediaType.APPLICATION_JSON).content(COMMENT_JSON))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "MEMBER")
    @DisplayName("POST /posts/{id}/comments → giriş yapan MEMBER yorum yapar, 201")
    void postComment_member_201() throws Exception {
        mockMvc.perform(post("/posts/" + seededPostId + "/comments")
                        .contentType(MediaType.APPLICATION_JSON).content(COMMENT_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.text").value("Harika yazı"));
    }

    // ---- kayıt ----
    @Test
    @DisplayName("POST /register → herkese açık, 201 (şifre dönmez)")
    void register_public_201() throws Exception {
        String body = "{\"username\":\"yeni\",\"password\":\"sifre123\",\"role\":\"MEMBER\"}";
        mockMvc.perform(post("/register").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.username").value("yeni"))
                .andExpect(jsonPath("$.password").doesNotExist());
    }
}
