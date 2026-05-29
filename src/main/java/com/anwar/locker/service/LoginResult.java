package com.anwar.locker.service;

import com.anwar.locker.domain.User;

import java.util.List;

public class LoginResult {
    public final User user;
    public final List<String> notifications;

    public LoginResult(User user, List<String> notifications) {
        this.user = user;
        this.notifications = notifications;
    }
}
