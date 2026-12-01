package com.bookcompany.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookcompany.entity.BookDetais;

public interface BookDetailsRepository extends JpaRepository<BookDetais, Long>{
	
	List<BookDetais> findByBookNameAllIgnoreCase(String bookName);

}
