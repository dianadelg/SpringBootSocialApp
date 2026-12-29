package com.example.socialapp.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.socialapp.model.Post;
import com.example.socialapp.repository.PostRepository;

/*
 * @Service tells Spring that this class
 * is part of our application's service layer.
 *
 * Spring will create and manage an instance
 * of this class as a Spring bean.
 */
@Service
public class PostService {
	// Post Service - coordinates the work. Does things individual posts shouldn't
	// have the responsibility to do, like:
	// generating unique ids, coordinating notifications, getting/creating posts
	// essentially, manages operations involving posts

	private final UserService userService;
	private final PostRepository postRepository;


	/*
	 * private - controls who can directly access the attribute final - prevents
	 * variable from being reassigned after initialization
	 */

	// constructor to initialize
	public PostService(UserService userService, PostRepository postRepository) {
		this.userService = userService; //using this so we can do user existence validation
		//we don't want someone creating a post that belongs to a nonexistent user
		this.postRepository = postRepository;
	}

	public List<Post> getPosts() {
		// Retrieve all persisted posts from the database.
		return postRepository.findAll();
	}

	public Post createPost(Long userId, String content) { // coordinates the entire process of creating and storing a
															// post
	    if (userId == null || userService.getUserById(userId) == null) {
	        return null;
	        //business rule: we cannot create a post for a nonexistent user.
	    }
		Post newPost = new Post(userId, content);
		return postRepository.save(newPost);
	} // this is the functionality for creating a post, but we need to call it via our
		// PostController, which receives the request and this service will perform the
		// createPost
		// action
	
	public Post getPostById(Long id) {
		return postRepository.findById(id).orElse(null);
	}
	
	public List<Post> getPostsByUserId(Long userId) {
	    // Create a list to hold matching posts.
		return postRepository.findByUserId(userId);
	   
	} //this is to match our controller update to include userId
	//we will need the corresponding service method to actually grab the posts by userid and
	//return all posts created by the userId

	/*
	 * Model vs. Service:
	 *
	 * Post represents ONE individual post, including its attributes and behavior.
	 *
	 * PostService coordinates operations involving posts, such as creating,
	 * retrieving and saving them.
	 *
	 * We can have many Post objects without needing many PostService objects.
	 *
	 * Memory cue: Model = the thing. Service = coordinates the work involving the
	 * thing.
	 *
	 *
	 * PostService coordinates business operations involving posts.
	 *
	 * Responsibilities:
	 * - Validate business rules.
	 * - Coordinate with other services.
	 * - Use PostRepository to retrieve and persist posts.
	 *
	 * PostgreSQL is responsible for persistent storage
	 * and generating unique post IDs.
	 *
	 * Model = the thing.
	 * Service = coordinates work involving the thing.
	 * Repository = provides access to persisted data.
	 */

}
