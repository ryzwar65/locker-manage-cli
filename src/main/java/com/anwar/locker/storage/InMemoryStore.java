package com.anwar.locker.storage;

import com.anwar.locker.domain.Locker;
import com.anwar.locker.domain.User;

import java.util.LinkedHashMap;
import java.util.Map;

public class InMemoryStore {
    public final Map<String, User> users = new LinkedHashMap<>();
    public final Map<String, Locker> lockers = new LinkedHashMap<>();
}
