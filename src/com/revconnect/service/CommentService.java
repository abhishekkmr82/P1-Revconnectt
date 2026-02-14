package com.revconnect.service;

import com.revconnect.dao.CommentDao;

public class CommentService {

    private CommentDao commentDao = new CommentDao();

    // =========================
    // ADD COMMENT
    // =========================
    public void addComment(int postId, int userId, String content) throws Exception {

        // Basic validation
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("Comment cannot be empty");
        }

        commentDao.addComment(postId, userId, content);
    }

    // =========================
    // VIEW COMMENTS
    // =========================
    public void viewComments(int postId) throws Exception {
        commentDao.viewComments(postId);
    }
}
