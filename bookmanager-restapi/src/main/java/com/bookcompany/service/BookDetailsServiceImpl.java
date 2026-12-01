package com.bookcompany.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.bookcompany.entity.BookDetais;
import com.bookcompany.repository.BookDetailsRepository;

@Service
public class BookDetailsServiceImpl implements BookDetailsService {
	
	@Autowired
	private BookDetailsRepository bookDetailsRepository;

	@Override
	public BookDetais saveDetails(BookDetais bookDetais) {
		return bookDetailsRepository.save(bookDetais);
		
	}

	@Override
	public List<BookDetais> showAllDetails() {
		return bookDetailsRepository.findAll();
	}

	@Override
	public BookDetais pickDetailsByID(Long id) {
		return bookDetailsRepository.findById(id).orElseThrow(
				()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"id not found"+id));
	}

	@Override
	public List<BookDetais> showDetailsByName(String bookName) {
		return bookDetailsRepository.findByBookNameAllIgnoreCase(bookName);
		
	}

	@Override
	public BookDetais deletBookDetais(Long id) {
		BookDetais bookDetais = pickDetailsByID(id);
		bookDetailsRepository.delete(bookDetais);
		return bookDetais;
	}

}
