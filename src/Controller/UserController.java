package Controller;

import Model.*;
import View.*;

import java.util.ArrayList;


public class UserController {
    private PostModel post;
    TimelineView timeline_view = new TimelineView();
    CommentView comment_view = new CommentView();

    public UserController(PostModel post , TimelineView timeline_view, CommentView comment_view){
        this.post = post;
        this.timeline_view = timeline_view;
        this.comment_view = comment_view;
    }

    public void updateTimelineview (){
        timeline_view.PrintPost(post.GetUser(),post.RetriveContent());
    }
    public void updateCommentview (){
        ArrayList<Comment> comments = post.GetComments();
        for(Comment c: comments) {
            System.out.println(c.GetName() + c.GetText());
        }
    }


}
