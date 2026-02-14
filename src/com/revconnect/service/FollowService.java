package com.revconnect.service;

import com.revconnect.dao.FollowDao;

public class FollowService {

    private FollowDao followDao = new FollowDao();

    // =========================
    // FOLLOW A USER
    // =========================
    public void follow(int followerId, int followedId) throws Exception {

        // Prevent self-follow
        if (followerId == followedId) {
            throw new IllegalArgumentException("You cannot follow yourself");
        }

        followDao.followUser(followerId, followedId);
    }

    // =========================
    // UNFOLLOW A USER
    // =========================
    public void unfollow(int followerId, int followedId) throws Exception {
        followDao.unfollowUser(followerId, followedId);
    }

    // =========================
    // VIEW FOLLOWING LIST
    // =========================
    public void viewFollowing(int userId) throws Exception {
        followDao.viewFollowing(userId);
    }
}
