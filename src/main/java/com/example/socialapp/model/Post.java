package com.example.socialapp.model;
/*
Model represents what we manage internally. DTOs represent what we exchange externally
DTOs help separate our API contract from our internal implementation -- we still need backend validation and/or authorization with this
*/

public class Post {
	//Post class - A unique identifier for each post. Represents a thing (an individual social media post!) 
	
	/*
     * Long allows us to store large whole numbers.
     */
    private Long id;

    /*
     * The name of the person who created the post.
     */
    private final Long userId; //changing this for author now, made it final because a user can edit their post's content 
    //but should not be able to transfer ownership of their post to another user

	/*
     * The text content of the post.
     */
    private String content;

    /*
     * Constructor:
     * Creates a new Post object with an ID,
     * an author, and content.
     */
    public Post(Long id, Long userId, String content) { //creates the actual post object
        this.id = id;
        this.userId = userId;
        this.content = content;
    }
    
    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserId() {
		return userId;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}
}
