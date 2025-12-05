package com.mario.bookstore.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mario.bookstore.models.Role;

@Repository
public interface RoleRepo extends JpaRepository<Role, Integer>{

}
