package com.mario.bookstore.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.mario.bookstore.models.Category;
import com.mario.bookstore.services.CategoryService;

@Controller
@RequestMapping("/manager/categories")
public class CategoryController {
	private final CategoryService cateService;
	
	public CategoryController(CategoryService cateService) {
		this.cateService = cateService; 
	}
	
	@GetMapping("")
	public String allCategories(Model model) {
		List<Category> categories = cateService.allCategory();
		model.addAttribute("categories",categories);
		return "category/categories";
	}
	
	@GetMapping("add")
	public String addCategoryPage() {
		return "category/addCategory";
	}
	
	@PostMapping("add")
	public String addCategory(@RequestParam String name) {
		cateService.addCategory(name);
		return "redirect:/manager/categories";
	}
	
	@GetMapping("edit/{id}")
	public String editCategoryPage(@PathVariable Integer id, Model model) {
		Category categories = cateService.getById(id);
		model.addAttribute("categories", categories);
		return "category/editCategory";
	}
	
	@PostMapping("edit/{id}")
	public String editCategory(@PathVariable Integer id, String name) {
		cateService.updateCategory(id, name);
		return "redirect:/manager/categories";
	}
	
	@GetMapping("drop/{id}")
	public String deleteCategory(@PathVariable Integer id) {
		cateService.deleteCategory(id);
		return "redirect:/manager/categories";
	}
}
