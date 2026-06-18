package com.code2work.blogapi.dto;

import jakarta.validation.constraints.NotBlank;

public class PostRequest {

    @NotBlank(message = "Başlık boş olamaz")
    private String title;

    @NotBlank(message = "İçerik boş olamaz")
    private String content;

    @NotBlank(message = "Yazar kullanıcı adı boş olamaz")
    private String authorUsername;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getAuthorUsername() { return authorUsername; }
    public void setAuthorUsername(String authorUsername) { this.authorUsername = authorUsername; }
}
