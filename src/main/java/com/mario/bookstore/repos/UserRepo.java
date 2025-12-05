package com.mario.bookstore.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mario.bookstore.models.AppUser;

@Repository
public interface UserRepo extends JpaRepository<AppUser, Long>{
	Optional<AppUser> findByUsername(String name);
}
