package com.example.socialapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.socialapp.model.Post;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findByUserId(Long userId); //derived query methods. findById() only searches by the primary key of the post. What if we want to search by another attribute?
//    findBy	Retrieve matching records
//    UserId	Search using the entity's userId field (java attribute, not SQL column name user_id)
//    Long userId	The value we're searching for
//    List<Post>	Return all matching posts
}

/* in the extends part:
JpaRepository		An interface provided by Spring Data JPA
Post				The entity type our repository manages
Long				The data type of that entity's primary key
extends				Our interface inherits the parent interface's methods

Spring Data JPA supplies a repository implementation at runtime, so we don't need to manually implement all these common database operations.

save()			Persist or update an entity
findAll()		Retrieve all entities
findById()		Retrieve an entity by primary key
existsById()	Check whether an entity exists
deleteById()	Delete an entity by primary key
count()			Count entities
*/