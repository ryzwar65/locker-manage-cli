package com.anwar.locker.domain;

import java.util.ArrayList;
import java.util.List;

public class Locker {
    private final String id;
    private String reservedBy = null;
    private final List<String> queue = new ArrayList<>();

    public Locker(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public String getReservedBy() {
        return reservedBy;
    }

    public void setReservedBy(String userName) {
        this.reservedBy = userName;
    }

    public List<String> getQueue() {
        return queue;
    }

    public boolean isInQueue(String userName) {
        return queue.contains(userName);
    }

    public boolean isReservedBy(String userName) {
        return userName.equals(reservedBy);
    }

    public LockerStatus getStatus(){
        return reservedBy == null ? LockerStatus.AVAILABLE : LockerStatus.RESERVED;
    }
}
