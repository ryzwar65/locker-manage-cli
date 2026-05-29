
package com.anwar.locker.service;

import com.anwar.locker.domain.User;
import com.anwar.locker.exception.UnauthorizedException;

public class SessionService {

    private User current = null;
    private final UserService userService;

    public SessionService(UserService userService) {
        this.userService = userService;
    }

    public LoginResult login(String name) {
        User user = userService.findOrCreate(name);
        this.current = user;
        return new LoginResult(user, user.drainNotification());
    }

    public User logout() {
        User user = requireCurrentUser();
        this.current = null;
        return user;
    }

    public User currentUser() {
        return current;
    }

    public User requireCurrentUser() {
        if (current == null) {
            throw new UnauthorizedException("You must be logged in to perform this action.");
        }
        return current;
    }

    public User requireAdmin() {
        User user = requireCurrentUser();
        if (!user.isAdmin()) {
            throw new UnauthorizedException("Only admin can perform this action.");
        }
        return user;
    }
}
