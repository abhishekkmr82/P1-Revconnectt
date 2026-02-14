package com.revconnect.service;

import com.revconnect.dao.PostDao;

public class PostService {

    private PostDao postDao = new PostDao();

    // =========================
    // CREATE POST
    // =========================
    public void createPost(String content, int userId) throws Exception {

        // Basic validation (extra safety)
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("Post content cannot be empty");
        }

        postDao.createPost(userId, content);
    }

    // =========================
    // VIEW MY POSTS
    // =========================
    public void viewMyPosts(int userId) throws Exception {
        postDao.viewMyPosts(userId);
    }

    // =========================
    // VIEW FEED
    // =========================
    public void viewFeed(int userId) throws Exception {
        postDao.viewFeed(userId);
    }
}
