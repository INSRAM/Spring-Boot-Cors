package com.spring.services_cors.dto;

public class Greetings {

    private final long id;
    private final String content;

    public Greetings(){
        this.id = -1;
        this.content = "";
    }

    public Greetings(long id, String content){
        this.id = id;
        this.content = content;
    }

    public long getId() {
        return id;
    }

    public String getContent() {
        return content;
    }
}
