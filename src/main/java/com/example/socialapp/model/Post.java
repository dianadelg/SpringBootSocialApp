package com.example.socialapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/*
Model represents what we manage internally. DTOs represent what we exchange externally
DTOs help separate our API contract from our internal implementation -- we still need backend validation and/or authorization with this
*/
@Entity //represents data that JPA can persist
@Table(name="posts") //this is mapping our Post class to the postgres table
public class Post {
	//Post class - A unique identifier for each post. Represents a thing (an individual social media post!) 
	
	/*
     * Long allows us to store large whole numbers.
     */
	//map our attributes to columns
	@Id //primary key
	@GeneratedValue(strategy = GenerationType.IDENTITY)//autoincrementing identity column
    @Column(name="post_id") //db column name
	private Long id;

    /*
     * The name of the person who created the post.
     */
	@Column(name = "user_id", nullable = false, updatable = false)
	private Long userId; //changing this for author now, made it final because a user can edit their post's content 
    //but should not be able to transfer ownership of their post to another user
	//originally this was final, but JPA requires persistent instance fields to be non-final. Hibernate needs to populate them when reconstructing objects from database records.
	//We can still protect ownership by:
	//	- Keeping the attribute private.
	//	- Not providing a setUserId() method.
	//	- Using updatable = false to prevent Hibernate from including it in generated updates.
	
	/*
     * The text content of the post.
     */
	@Column(name = "content", nullable = false, length = 500)
	private String content;

    /*
     * Constructor:
     * Creates a new Post object with an ID,
     * an author, and content.
     */
    public Post(Long userId, String content) { //creates the actual post object
        //this.id = id; no longer need this since value handled by db
        this.userId = userId;
        this.content = content;
    }
    
    protected Post() {
    	//required by JPA - if hibernated wanted to retrieve a db record
    	//the protexted no-arg constructor allows it to instatiate a Post and populate its fields
    }
    
    public Long getId() {
		return id;
	}

//	public void setId(Long id) {
//		this.id = id;
//	}
    //removing this because our app should not manually change a generated primary key

	public Long getUserId() {
		return userId;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}
	
	//Dependency	Responsibility
	//Spring Data JPA	Provides repository support and brings in Hibernate, which maps Java objects to database records
	//PostgreSQL JDBC Driver	Enables Java to communicate with PostgreSQL
}
