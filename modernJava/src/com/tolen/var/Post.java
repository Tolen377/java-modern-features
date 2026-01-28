package com.tolen.var;

public class Post {
    private String username;
    private String text;

    public Post(String username, String text) {
        this.username = username;
        this.text = text;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getUsername() {
        return username;
    }

    public String getText() {
        return text;
    }

    @Override
    public String toString() {
        return "Post{" +
                "username='" + username + '\'' +
                ", text='" + text + '\'' +
                '}';
    }
}