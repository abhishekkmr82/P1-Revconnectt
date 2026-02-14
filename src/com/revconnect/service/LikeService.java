package com.revconnect.service;

import com.revconnect.dao.LikeDao;

public class LikeService {

    private LikeDao likeDao = new LikeDao();

    // =========================
    // LIKE A POST
    // =========================
    public void like(int postId, int userId) throws Exception {
        likeDao.likePost(postId, userId);
    }

    // =========================
    // UNLIKE A POST
    // =========================
    public void unlike(int postId, int userId) throws Exception {
        likeDao.unlikePost(postId, userId);
    }

    // =========================
    // GET TOTAL LIKES
    // =========================
    public int getLikes(int postId) throws Exception {
        return likeDao.getLikeCount(postId);
    }
}
