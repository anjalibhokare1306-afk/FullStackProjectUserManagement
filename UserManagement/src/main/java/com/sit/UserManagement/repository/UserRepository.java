package com.sit.UserManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sit.UserManagement.model.User;

public interface UserRepository extends JpaRepository<User,Long> {
	

}
