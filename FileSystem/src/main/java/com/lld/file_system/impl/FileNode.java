package com.lld.file_system.impl;

import com.lld.file_system.interfaces.FileSystemNode;

public class FileNode extends FileSystemNode {

    private String content;
    private String extension;

    public FileNode(String name) {
        super(name);
        this.extension = name.split("\\.")[0];
    }

    @Override
    public Boolean isFile() {
        return true;
    }

    @Override
    public void display(int depth) {
        String indent = " ".repeat(depth*2);
        System.out.println(indent+" "+ this.getName()+"\n");

    }


    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getExtension() {
        return extension;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }
}
