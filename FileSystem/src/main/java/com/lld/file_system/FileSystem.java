package com.lld.file_system;

import com.lld.file_system.impl.DirectoryNode;
import com.lld.file_system.impl.FileNode;
import com.lld.file_system.interfaces.FileSystemNode;

public class FileSystem {
    private FileSystemNode root;

    public FileSystem() {
        this.root = new DirectoryNode("/");
    }

    public boolean createPath(String path){
        if(!path.startsWith("/")) { //add more validation like empty or null check
            return false;
        }
        String[] pathSplits = path.split("/");
        FileSystemNode current = root;
        for(int i = 1;i<pathSplits.length-1;i++){
            String cmp = pathSplits[i];
            if(cmp.isEmpty())
                continue;
            if(!current.getChildren().containsKey(cmp)){
                current.getChildren().put(cmp, new DirectoryNode(cmp));
            }
            if(current.getChildren().get(cmp).isFile()){
                return false;
            }
            current = current.getChildren().get(cmp);
        }
        //validation if the last cmp already exists or is empty
        if(pathSplits[pathSplits.length-1].contains(".")){
            current.getChildren().put(pathSplits[pathSplits.length-1], new FileNode(pathSplits[pathSplits.length-1]));
        }
        else{
            current.getChildren().put(pathSplits[pathSplits.length-1], new DirectoryNode(pathSplits[pathSplits.length-1]));
        }
        return true;
    }

    public boolean deletePath(String path){
        if(!path.startsWith("/")) { //add more validation like empty or null check
            return false;
        }
        String[] pathSplits = path.split("/");
        FileSystemNode current = root;
        for(int i = 1;i<pathSplits.length-1;i++){
            String cmp = pathSplits[i];
            if(cmp.isEmpty())
                continue;
            if(!current.getChildren().containsKey(cmp)){
                return false;
            }
            current = current.getChildren().get(cmp);
        }
        current.getChildren().remove(pathSplits[pathSplits.length-1]);
        return true;
    }

    public void display(){
        root.display(0);
    }

    public String getFileContent(String path){
        if(!path.startsWith("/")) { //add more validation like empty or null check
            return "";
        }
        String[] pathSplits = path.split("/");
        FileSystemNode current = root;
        for(int i = 1;i<pathSplits.length;i++){
            String cmp = pathSplits[i];
            if(cmp.isEmpty())
                continue;
            if(!current.getChildren().containsKey(cmp)){
                return "";
            }
            current = current.getChildren().get(cmp);
        }
        FileNode node = (FileNode) current;
        return node.getContent();
    }

    public boolean setFileContent(String path, String content){
        if(!path.startsWith("/")) { //add more validation like empty or null check
            return false;
        }
        String[] pathSplits = path.split("/");
        FileSystemNode current = root;
        for(int i = 1;i<pathSplits.length;i++){
            String cmp = pathSplits[i];
            if(cmp.isEmpty())
                continue;
            if(!current.getChildren().containsKey(cmp)){
                return false;
            }
            current = current.getChildren().get(cmp);
        }
        FileNode node = (FileNode) current;
        node.setContent(content);
        return true;
    }
}
