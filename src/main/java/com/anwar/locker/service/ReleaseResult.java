
package com.anwar.locker.service;

import com.anwar.locker.domain.Locker;

public class ReleaseResult {
    public final Locker locker;
    public final String reassignedTo; // null if nobody was waiting

    public ReleaseResult(Locker locker, String reassignedTo) {
        this.locker = locker;
        this.reassignedTo = reassignedTo;
    }
}
