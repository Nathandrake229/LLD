package com.lld.file_system.impl;

import com.lld.file_system.interfaces.FileSystemNode;

import java.io.File;

public class DirectoryNode extends FileSystemNode {

    public DirectoryNode(String name) {
        super(name);
    }

    @Override
    public Boolean isFile() {
        return false;
    }

    @Override
    public void display(int depth) {
        String indent = " ".repeat(depth*2);
        StringBuilder currentDir = new StringBuilder(indent + " " + this.getName() + " " + this.getChildren().size() + " files\n");
        System.out.println(currentDir);
        for(FileSystemNode child : this.getChildren().values()){
            child.display(depth + 1);
        }
    }
}
