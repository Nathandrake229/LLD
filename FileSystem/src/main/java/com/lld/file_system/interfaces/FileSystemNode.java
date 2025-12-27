package com.lld.file_system.interfaces;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public abstract class FileSystemNode {
    private String name;
    private Long createdTimestamp;
    private Long lastModifiedTimestamp;
    private Map<String, FileSystemNode> children;

    public FileSystemNode(String name) {
        this.name = name;
        this.lastModifiedTimestamp = System.currentTimeMillis();
        this.createdTimestamp = System.currentTimeMillis();
        this.children = new ConcurrentHashMap<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getCreatedTimestamp() {
        return createdTimestamp;
    }

    public void setCreatedTimestamp(Long createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
    }

    public Long getLastModifiedTimestamp() {
        return lastModifiedTimestamp;
    }

    public void setLastModifiedTimestamp(Long lastModifiedTimestamp) {
        this.lastModifiedTimestamp = lastModifiedTimestamp;
    }

    abstract public Boolean isFile();
    abstract public void display(int depth);

    public Map<String, FileSystemNode> getChildren() {
        return children;
    }

    public void setChildren(Map<String, FileSystemNode> children) {
        this.children = children;
    }
}
