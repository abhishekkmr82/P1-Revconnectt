package com.revconnect.service;

import com.revconnect.dao.UserDao;
import com.revconnect.model.User;

public class UserService {

    UserDao dao = new UserDao();

    public void register(User user) throws Exception {
        dao.register(user);
    }

    public User login(String email, String password) throws Exception {
        return dao.login(email, password);
    }
}
