package com.mario.bookstore.controllers;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;

import com.mario.bookstore.dto.BookDto;
import com.mario.bookstore.models.Book;
import com.mario.bookstore.models.Category;
import com.mario.bookstore.services.BookService;
import com.mario.bookstore.services.CategoryService;

@Controller
@RequestMapping("/books")
public class BookController {
	private final BookService bookService;
	private final CategoryService cateService;
	private static final String UPLOAD_DIR = "src/main/resources/static/images/";
	
	public BookController(BookService bookService, CategoryService cateService) {
		this.bookService = bookService;
		this.cateService = cateService;
	}
	
	@GetMapping("")
	public String all(Model model) {
		List<Book> books = bookService.allBooks();
		List<Category> categories = cateService.allCategory();
		model.addAttribute("categories", categories);
		model.addAttribute("books", books);
		return "book/books";
	}
	
	@GetMapping("add")
	public String addBookPage(Model model) {
		List<Category> categories = cateService.allCategory();
		model.addAttribute("categories", categories);
		return "book/addBook";
	}
	
	private String saveFile(MultipartFile file) {
		try {
			Path uploadPath = Paths.get(UPLOAD_DIR);
			if(!Files.exists(uploadPath)) {
				Files.createDirectories(uploadPath);
			}
			String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
			Path filePath = uploadPath.resolve(fileName);
			Files.copy(file.getInputStream(),filePath);
			return fileName;
		}catch(IOException e) {
			System.out.println("Error Saving File" + e.getMessage());
			return null;
		}
	}
	
	@PostMapping("add")
	public String addBook(@ModelAttribute BookDto bookDto) {
		Book book = new Book();
		if(!bookDto.getCoverImage().isEmpty()) {
			String fileName = saveFile(bookDto.getCoverImage());
			book.setCoverImageUrl(fileName);
		}
		book.setTitle(bookDto.getTitle());
		book.setAuthor(bookDto.getAuthor());
		book.setPublicationDate(bookDto.getPublicationDate());
		book.setDescription(bookDto.getDescription());
		book.setPrice(bookDto.getPrice());
		book.setStock(bookDto.getStock());
		
		Category cate = cateService.getById(bookDto.getCategoryId());
		book.setCategory(cate);
		
		bookService.addBook(book);
		
		return "redirect:/books";
	}
	
	@GetMapping("edit/{id}")
	public String editBookPage(@PathVariable Long id, Model model) {
		Book book = bookService.getById(id);
		List<Category> category = cateService.allCategory();
		model.addAttribute("category",category);
		model.addAttribute("book", book);
		return "book/editBook";
	}
	
	@PostMapping("edit/{id}")
	public String editBook(@PathVariable Long id, @ModelAttribute BookDto bookDto) {
		Book book = bookService.getById(id);
		book.setTitle(bookDto.getTitle());
		book.setAuthor(bookDto.getAuthor());
		book.setPublicationDate(bookDto.getPublicationDate());
		book.setDescription(bookDto.getDescription());
		book.setPrice(bookDto.getPrice());
		book.setStock(bookDto.getStock());
		book.setCategory(cateService.getById(bookDto.getCategoryId()));
		if(!bookDto.getCoverImage().isEmpty()) {
			String fileName = saveFile(bookDto.getCoverImage());
			book.setCoverImageUrl(fileName);
		}
		bookService.updateBook(book);
		return "redirect:/books";
	}
	
	@GetMapping("bycate/{id}")
	public String bookByCate(@PathVariable Integer id, Model model) {
		Category category = cateService.getById(id);
		Set<Book> book = category.getBooks();
		List<Category> categories = cateService.allCategory();
		model.addAttribute("categories", categories);
		model.addAttribute("books", book);
		return "book/books";
	}
	
	@GetMapping("drop/{id}")
	public String deleteBook(@PathVariable Long id) {
		bookService.dropBook(id);
		return "redirect:/books";
	}
}
