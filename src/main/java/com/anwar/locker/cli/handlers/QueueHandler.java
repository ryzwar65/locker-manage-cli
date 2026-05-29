package com.anwar.locker.cli.handlers;

import com.anwar.locker.cli.Command;
import com.anwar.locker.exception.ValidationException;
import com.anwar.locker.service.QueueService;
import com.anwar.locker.service.SessionService;

public class QueueHandler implements Command {

    private final SessionService session;
    private final QueueService queues;

    public QueueHandler(SessionService session, QueueService queues) {
        this.session = session;
        this.queues = queues;
    }

    @Override
    public String getName() { return "queue"; }

    @Override
    public String execute(String[] args) {
        if (args.length != 1) {
            throw new ValidationException("Usage: queue <locker-id>");
        }
        String userName = session.requireCurrentUser().getName();
        int position = queues.join(args[0], userName);
        return "You have joined the queue for locker " + args[0] + " at position " + position + ".";
    }
}
