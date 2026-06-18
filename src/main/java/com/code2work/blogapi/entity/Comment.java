package com.code2work.blogapi.entity;

import jakarta.persistence.*;

/** Bir gönderiye yapılan yorum. postId ile gönderiye bağlıdır. */
@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long postId;

    @Column(nullable = false, length = 1000)
    private String text;

    @Column(nullable = false)
    private String authorUsername;

    public Comment() {
    }

    public Comment(Long postId, String text, String authorUsername) {
        this.postId = postId;
        this.text = text;
        this.authorUsername = authorUsername;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getPostId() { return postId; }
    public void setPostId(Long postId) { this.postId = postId; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public String getAuthorUsername() { return authorUsername; }
    public void setAuthorUsername(String authorUsername) { this.authorUsername = authorUsername; }
}
