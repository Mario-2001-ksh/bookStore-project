package com.mario.bookstore.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mario.bookstore.exceptions.CategoryNotFoundException;
import com.mario.bookstore.models.Category;
import com.mario.bookstore.repos.CategoryRepo;

@Service
public class CategoryService {
	private final CategoryRepo cateRepo;
	
	public CategoryService(CategoryRepo cateRepo) {
		this.cateRepo = cateRepo;
	}
	
	public List<Category> allCategory(){
		List<Category> categories = cateRepo.findAll();
		return categories;
	}
	
	public Category getById(Integer id) {
		Category cate = cateRepo.findById(id).orElseThrow(() -> new CategoryNotFoundException("No Category with that id!"));
		return cate;
	}
	
	public void addCategory(String name) {
		Category cate = new Category();
		cate.setName(name);
		cateRepo.save(cate);
	}
	
	public void updateCategory(Integer id, String name) {
		Category existCate = cateRepo.findById(id).orElseThrow(() -> new RuntimeException("No Category with that id!"));
		if(existCate != null) {
			existCate.setName(name);
			cateRepo.save(existCate);
		}
	}
	
	public void deleteCategory(Integer id) {
		Category existCate = cateRepo.findById(id).orElseThrow(() -> new RuntimeException("No Category with that id!"));
		if(existCate != null) {
			cateRepo.delete(existCate);
		}
	}
}
