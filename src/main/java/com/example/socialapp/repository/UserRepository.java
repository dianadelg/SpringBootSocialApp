package com.example.socialapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.socialapp.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
