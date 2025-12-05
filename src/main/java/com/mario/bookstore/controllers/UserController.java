package com.mario.bookstore.controllers;
import java.util.List;
import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.mario.bookstore.models.AppUser;
import com.mario.bookstore.models.Role;
import com.mario.bookstore.services.RoleService;
import com.mario.bookstore.services.UserService;

import jakarta.validation.Valid;


@Controller
public class UserController {

	private final UserService userService;
	private final RoleService roleService;
	private final PasswordEncoder passwordEncoder;
	
	public UserController(UserService userService, RoleService roleService, PasswordEncoder passwordEncoder) {
		this.userService= userService;
		this.roleService = roleService;
		this.passwordEncoder = passwordEncoder;
	}
	
	@GetMapping("users")
	public String allUser(Model model) {
		List<AppUser> users = userService.allUser();
		model.addAttribute("users", users);
		return "user/users";
	}
	
	@GetMapping("login")
	public String loginPage() {
		return "user/login";
	}
	
//	@GetMapping("register")
//	public String registerPage() {
//		return "user/register";
//	}
	
	@GetMapping("/register")
	public String registerPage(Model model) {
		AppUser user = new AppUser();
		model.addAttribute("user", user);
		return "user/register";
	}
	
//	@PostMapping("register")
//	public String register(@ModelAttribute UserDto userDto) {
//		AppUser user = new AppUser();
//		user.setUsername(userDto.getUsername());
//		user.setEmail(userDto.getEmail());
//		user.setPassword(passwordEncoder.encode(userDto.getPassword()));
//		userService.addUser(user);
//		return "user/login";
//	}
	
	@PostMapping("/register")
	public String register( @Valid @ModelAttribute(" user") AppUser user, BindingResult result, Model model) {
		if(result.hasErrors()) {
			return "user/register";
		}else {
			user.setUsername(user.getUsername());
			user.setEmail(user.getEmail());
			user.setPassword(passwordEncoder.encode(user.getPassword()));
			userService.addUser(user);
			return "user/login";
		}
		
	}
	
	@GetMapping("admin/users/edit/{id}")
	public String editUserPage(@PathVariable Long id, Model model) {
		List<Role> roles = roleService.all();
		AppUser user = userService.getUserByID(id);
		Set<Role> userRoles = user.getRoles();
		
		model.addAttribute("roles",roles);
		model.addAttribute("userRoles",userRoles);
		model.addAttribute("userId", id);
		
		return "user/editUser";
	}
	
	@GetMapping("admin/users/add/role/{uid}/{rid}")
	public String addRowToUser(@PathVariable Long uid, @PathVariable Integer rid) {
		userService.addRoleToUser(uid, rid);
		return "redirect:/admin/users/edit/" + uid;
	}
	
	@GetMapping("admin/users/remove/role/{uid}/{rid}")
	public String removeRowToUser(@PathVariable Long uid, @PathVariable Integer rid) {
		userService.removeRoleFromUser(uid, rid);
		return "redirect:/admin/users/edit/" + uid;
	}
}
