package com.analyzer.model;

import java.util.ArrayList;
import java.util.List;

public class ThreadInfo {

    public enum State {
        RUNNABLE, BLOCKED, WAITING, TIMED_WAITING, NEW, TERMINATED, UNKNOWN
    }

    private String name;
    private long threadId;
    private State state;
    private boolean isDaemon;
    private List<String> stackTrace = new ArrayList<>();
    private String waitingOnLock;
    private List<String> locksHeld = new ArrayList<>();

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public long getThreadId() { return threadId; }
    public void setThreadId(long threadId) { this.threadId = threadId; }

    public State getState() { return state; }
    public void setState(State state) { this.state = state; }

    public boolean isDaemon() { return isDaemon; }
    public void setDaemon(boolean daemon) { isDaemon = daemon; }

    public List<String> getStackTrace() { return stackTrace; }
    public void setStackTrace(List<String> stackTrace) { this.stackTrace = stackTrace; }

    public String getWaitingOnLock() { return waitingOnLock; }
    public void setWaitingOnLock(String waitingOnLock) { this.waitingOnLock = waitingOnLock; }

    public List<String> getLocksHeld() { return locksHeld; }
    public void setLocksHeld(List<String> locksHeld) { this.locksHeld = locksHeld; }

    @Override
    public String toString() {
        return String.format("Thread[namse=%s, state=%s, waitingOn=%s]",
                name, state, waitingOnLock);
    }
}