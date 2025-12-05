package com.mario.bookstore.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mario.bookstore.models.Book;

@Repository
public interface BookRepo extends JpaRepository<Book, Long>{
	
}
