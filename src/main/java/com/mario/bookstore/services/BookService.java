package com.mario.bookstore.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mario.bookstore.models.Book;
import com.mario.bookstore.repos.BookRepo;

@Service
public class BookService {
	private final BookRepo bookRepo;
	
	public BookService(BookRepo bookRepo) {
		this.bookRepo = bookRepo;
	}
	
	public List<Book> allBooks(){
		List<Book> books = bookRepo.findAll();
		return books;
	}
	
	public Book getById(Long id) {
		Book book = bookRepo.findById(id).orElseThrow(() -> new RuntimeException("No Book with that id!"));
		return book;
	}
	
	public void addBook(Book book) {
		bookRepo.save(book);
	}
	
	public void updateBook(Book book) {
		bookRepo.save(book);
	}
	
	public void dropBook(Long id) {
		Book book = bookRepo.findById(id).orElseThrow(() -> new RuntimeException("No Book with that id!"));
		bookRepo.delete(book);
	}
}
