package com.example.socialapp.dto;

//what user receives after submitting
/*
Request DTO - gets populated when Spring reads incoming JSON
the response DTO gets populated by our own java code, after the service creates the post
*/
public class PostResponse{

//TODO: declare the three private attributes
private final Long id;
private final Long userId; //author
private final String content;
//all final because we don't want anyone reassigning response values

//TODO: constructor accepting all three values
public PostResponse(Long id, Long userId, String content){
    this.id = id; //we use this instead of nextId name because this is representing a post that has already been created
    this.userId = userId;
    this.content = content;
}
//three arg constructor since our controller already knows all three vals

//TODO: getters

public Long getId() {
    return this.id;
}
public Long getUserId() {
    return this.userId;
}
public String getContent() {
    return this.content;
}

//NOTE: do not need setters because we're only using the object to send information back to the client

}