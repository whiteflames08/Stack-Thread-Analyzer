package com.analyzer.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ThreadDump {

    private Date threadDumpTime;
    private List<ThreadInfo> threads = new ArrayList<>();
    private String region;
    // the machine on which jstack was taken
    private String node;
    private String sourceFile;

    public Date getThreadDumpTime() {
        return threadDumpTime;
    }

    public void setThreadDumpTime(Date threadDumpTime) {
        this.threadDumpTime = threadDumpTime;
    }

    public String getNode() {
        return node;
    }

    public void setNode(String node) {
        this.node = node;
    }
    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getSourceFile() {
        return sourceFile;
    }

    public void setSourceFile(String sourceFile) {
        this.sourceFile = sourceFile;
    }

    public void addThread(ThreadInfo threadInfo) {
        if(threadInfo!= null) this.threads.add(threadInfo);
    }
    public List<ThreadInfo> getAllThreads() {
        return threads;
    }

    public List<ThreadInfo> getStateThreads(ThreadInfo.State state) {
        List<ThreadInfo> statethreads = new ArrayList<>();
        for (ThreadInfo thread : threads){
            if(thread.getState() == state) statethreads.add(thread);
        }
        return  statethreads;
    }

}
