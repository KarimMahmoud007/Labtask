package Model;

import java.util.ArrayList;


public class PostModel {
    String userName;
    String content;
    ArrayList<Comment> comments = new ArrayList<>();

    public PostModel(String name,String content){
        this.content = content;
        this.userName = name;
    }
    public String RetriveContent(){
        return this.content;
    }
    public void AddComment(Comment comment){
        this.comments.add(comment);
    }
    public String GetUser(){
        return this.userName;
    }
    public ArrayList<Comment> GetComments(){
        return this.comments;
    }

}
