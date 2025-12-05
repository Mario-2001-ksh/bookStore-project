package com.mario.bookstore.exceptions;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(Exception.class)
	public String handleException(Exception ex, Model model) {
		model.addAttribute("errorMsg", ex.getMessage());
		return "error";
	}
	
	@ExceptionHandler(CategoryNotFoundException.class)
	public String handleCategoryNottFoundException(Exception ex, Model model) {
		model.addAttribute("errorMsg", ex.getMessage());
		model.addAttribute("errorCode", "404");
		return "error";
	}
}
