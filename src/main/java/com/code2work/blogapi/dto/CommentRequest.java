package com.code2work.blogapi.dto;

import jakarta.validation.constraints.NotBlank;

public class CommentRequest {

    @NotBlank(message = "Yorum metni boş olamaz")
    private String text;

    @NotBlank(message = "Yazar kullanıcı adı boş olamaz")
    private String authorUsername;

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public String getAuthorUsername() { return authorUsername; }
    public void setAuthorUsername(String authorUsername) { this.authorUsername = authorUsername; }
}
