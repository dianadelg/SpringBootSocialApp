package com.example.socialapp.dto;

/*
This is a DTO -- data transfer object. used to carry data between processes, 
layers, or systems—most commonly across an API or network boundary—without dragging along business logic or internal database structures
We use a request DTO to capture JSON body information

in this, we can put additional fields, but the author only needs to supply their name and content because we do not want them controlling those attributes
instead, we can define a separate class specifying exactly what data our creation endpoint accepts

ADVANTAGES in doing this: 
- control: define which attributes clients can submit or receive
- separation of responsibilities: our internal model doesn't also have to represent every API request and response
- maintainability: we can change internal fields without breaking existing clients

we COULD implement a simple API without DTOs but separating these responsibilities becomes increasingly valuable as our app grows!
*/

//Responsibility of DTO is just for carrying information. Hence why it does not have createPost() method
//TL;DR: DTO carries instructions, service carries them out

//this class represents incoming data. what author submits
public class CreatePostRequest{
    //spring converts list of post objects into JSON and vice versa -- this is called serialization and deserialization
    //will use @RequestBody in controller to tell Spring to deserialize the incoming JSON into our DTO

    //TODO: declare the two private attributes
    private Long userId; //this is NOT final because for a DTO, we need to populate it during deserialization
    private String content; //do not want final because this will get reassigned when we edit content

    //no arg constructor
    public CreatePostRequest(){ //creates a container for incoming request data
        //both set to null by default
        //this will accomplish what we need. We can call this when creating a post
        //then use the setters to set author and content -- this is how we will do it to support the use of setters
        //alternatively, can do a two arg constructor to accept author and content
        //BUT do not need both
    }

    //getters and setters

    public Long getUserId() {
        return this.userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    } 
    
    public String getContent() {
        return this.content;
    }

    public void setContent(String content) {
        this.content = content;
    }

}