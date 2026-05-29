package com.anwar.locker.domain;

import java.util.ArrayList;
import java.util.List;

public class User {
    private static final String ADMIN_NAME = "admin";

    private final String name;
    private final List<String> pendingNotifications = new ArrayList<>();

    public User(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<String> getPendingNotifications() {
        return pendingNotifications;
    }

    public boolean isAdmin(){
        return ADMIN_NAME.equals(name);
    }

    public void addNotification(String notification) {
        pendingNotifications.add(notification);
    }

    public List<String> drainNotification(){
        List<String> drained = new ArrayList<>(pendingNotifications);
        pendingNotifications.clear();
        return drained;
    }
}
