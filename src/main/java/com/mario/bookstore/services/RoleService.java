package com.mario.bookstore.services;


import java.util.List;

import org.springframework.stereotype.Service;

import com.mario.bookstore.models.Role;
import com.mario.bookstore.repos.RoleRepo;


@Service
public class RoleService {
    private final RoleRepo roleRepo;
    
    public RoleService(RoleRepo roleRepo) {
    	this.roleRepo = roleRepo;
    }
    
    public void add(String name) {
    	Role role = new Role();
    	role.setName(name);
    	roleRepo.save(role);
    }
    
    public Role getByID(Integer id) {
    	Role role = roleRepo.findById(id).orElseThrow(() -> new RuntimeException("No Role with that id!"));
    	return role;
    }
    
    public List<Role> all(){
    	List<Role> roles = roleRepo.findAll();
    	return roles;
    }
    
    public void edit(Integer id, String name) {
    	Role role = roleRepo.findById(id).orElseThrow(() -> new RuntimeException("No Role with that id!"));
    	role.setName(name);
    	roleRepo.save(role);
    }
    
    public void drop(Integer id) {
    	Role role = roleRepo.findById(id).orElseThrow(() -> new RuntimeException("No Role with that id!"));
    	roleRepo.delete(role);
    }
    
}
