package com.anwar.locker.service;

import com.anwar.locker.domain.User;
import com.anwar.locker.storage.InMemoryStore;

import java.util.Optional;

public class UserService {

    private final InMemoryStore store;

    public UserService(InMemoryStore store) {
        this.store = store;
    }

    public User findOrCreate(String name) {
        return store.users.computeIfAbsent(name, User::new);
    }

    public Optional<User> find(String name) {
        return Optional.ofNullable(store.users.get(name));
    }
}
