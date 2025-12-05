package com.mario.bookstore.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.mario.bookstore.models.Role;
import com.mario.bookstore.services.RoleService;

@Controller
@RequestMapping("/admin/roles")
public class RoleController {
	private final RoleService roleService;
	
	public RoleController(RoleService roleService) {
		this.roleService = roleService;
	}
	
	@GetMapping("")
	public String allRoles(Model model) {
		List<Role> roles = roleService.all();
		model.addAttribute("roles", roles);
		return "role/roles";
	}
	
	@GetMapping("add")
	public String addRolePage() {
		return "role/addRole";
	}
	
	@PostMapping("add")
	public String addRole(@RequestParam String name) {
		roleService.add(name);
		return "redirect:/admin/roles";
	}
	
	@GetMapping("edit/{id}")
	public String editRolePage(@PathVariable Integer id, Model model) {
		Role role = roleService.getByID(id);
		model.addAttribute("role", role);
		return "role/editRole";
	}
	
	@PostMapping("edit/{id}")
	public String editRole(@PathVariable Integer id, String name) {
		roleService.edit(id, name);
		return "redirect:/admin/roles";
	}
	
	@GetMapping("drop/{id}")
	public String dropRole(@PathVariable Integer id) {
		roleService.drop(id);
		return "redirect:/admin/roles";
	}
}
