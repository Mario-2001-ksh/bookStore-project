package com.mario.bookstore.services;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.mario.bookstore.config.MyUserDetail;
import com.mario.bookstore.models.AppUser;
import com.mario.bookstore.models.Role;
import com.mario.bookstore.repos.RoleRepo;
import com.mario.bookstore.repos.UserRepo;

@Service
public class UserService implements UserDetailsService{

	private final UserRepo userRepo;
	private final RoleRepo roleRepo;
	
	public UserService(UserRepo userRepo, RoleRepo roleRepo) {
		this.userRepo = userRepo;
		this.roleRepo = roleRepo;
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<AppUser> user = userRepo.findByUsername(username);
		if(user.isPresent()) {
			return new MyUserDetail(user.get());
		}else {
			throw new UsernameNotFoundException("User Not Found!");
		}
	}
	
	public List<AppUser> allUser(){
		List<AppUser> user = userRepo.findAll();
		return user;
	}
	
	public void addUser(AppUser user) {
		userRepo.save(user);
	}
	
	public AppUser getUserByID(Long id) {
		Optional<AppUser> user = userRepo.findById(id);
		if(user.isPresent()) {
			return user.get();
		}else {
			throw new RuntimeException("Not Found that Id!");
		}
	}
	
	public void addRoleToUser(Long userId, Integer roleId) {
		Optional<Role> role = roleRepo.findById(roleId);
		if(role.isPresent()) {
			AppUser user = getUserByID(userId);
			Set<Role> roles = user.getRoles();
			roles.add(role.get());
			userRepo.save(user);
		}else {
			throw new RuntimeException("Not Found that Id!");
		}
	}
	
	public void removeRoleFromUser(Long userId, Integer roleId) {
		Optional<Role> role = roleRepo.findById(roleId);
		if(role.isPresent()) {
			AppUser user = getUserByID(userId);
			Set<Role> roles = user.getRoles();
			roles.remove(role.get());
			userRepo.save(user);
		}else {
			throw new RuntimeException("Not Found that Id!");
		}
	}
	
	public MyUserDetail getCurrentUserDetail() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		MyUserDetail userDetail = (MyUserDetail)auth.getPrincipal();
		return userDetail;
	}
	
	public AppUser getCurrentUser() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		MyUserDetail userDetail = (MyUserDetail)auth.getPrincipal();
		return userDetail.getUser();
	}


}
