package com.example.socialapp.dto;

public class UserResponse {
//what user gets after submitting account request
	
	private final Long userId;
	private final String firstName;
	private final String lastName;
	private final String username;
	//private final String email; REMOVE EMAIL. we are returning publically accessible profile info, the email is private
	//NOTE: make all response fields final because the response DTO is like taking a snapshot of the user's info at a particular time
	//even if a user changes their username tomorrow, it doesn't affect today's response 
	
	//five arg constructor
	public UserResponse(Long userId, String firstName, String lastName, String username) {
		this.userId = userId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.username = username;
	}

	public Long getUserId() {
		return userId;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getUsername() {
		return username;
	}
	
	//only need getters since this is for a response
}
