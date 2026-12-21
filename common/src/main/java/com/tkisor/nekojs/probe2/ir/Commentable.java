package com.tkisor.nekojs.probe2.ir;

import java.util.ArrayList;
import java.util.List;

public class Commentable {

    public final List<Comment> docs = new ArrayList<>();

    public void addComment(String comment) {
        docs.add(new Comment.Text(comment));
    }
}
