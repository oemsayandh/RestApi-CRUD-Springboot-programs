package com.bookcompany.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookcompany.entity.BookDetais;
import com.bookcompany.service.BookDetailsService;

@RestController
@RequestMapping("/book-details")
public class BookDetailsController {
	@Autowired
	private BookDetailsService bookDetailsService;
	
	@PostMapping
	public BookDetais saveBookDetails(@RequestBody BookDetais bookDetais) {
		return bookDetailsService.saveDetails(bookDetais);
	}
	
	@GetMapping
	public List<BookDetais> showAll() {
		return bookDetailsService.showAllDetails();
	}
	
	@GetMapping("/{id}") 
	public BookDetais pickById(@PathVariable Long id) {
		return bookDetailsService.pickDetailsByID(id);
		
	}
	
	@PutMapping("/{id}")
	public BookDetais modifyByID(@PathVariable Long id,@RequestBody BookDetais bookDetais) {
		bookDetailsService.pickDetailsByID(id);
		bookDetais.setId(id);
		return bookDetailsService.saveDetails(bookDetais);
		
	}
	
	@GetMapping("/search/{bookName}")
	public List<BookDetais> searchByname(@PathVariable String bookName) {
		return bookDetailsService.showDetailsByName(bookName);
	}
	
	@DeleteMapping("/{id}")
	public BookDetais deleteByid(@PathVariable Long id) {
		return bookDetailsService.deletBookDetais(id);
	}
	
	

}
