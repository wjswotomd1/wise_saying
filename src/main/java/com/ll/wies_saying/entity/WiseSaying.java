package com.ll.wies_saying.entity;

public class WiseSaying {

    private int id;
    private String comment;
    private  String authorName;

    public WiseSaying(int id, String comment, String authorName) {
        this.id = id;
        this.comment = comment;
        this.authorName = authorName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    @Override
    public String toString() {
        return id + " / " + authorName + " / " + comment;
    }
}
