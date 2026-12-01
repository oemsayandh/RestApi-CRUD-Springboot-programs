package com.bookcompany.service;

import java.util.List;

import com.bookcompany.entity.BookDetais;

public interface BookDetailsService {
	
	BookDetais saveDetails(BookDetais bookDetais);
	
	List<BookDetais> showAllDetails();
	
	BookDetais pickDetailsByID(Long id);
	
	List<BookDetais> showDetailsByName(String bookName);
	
	BookDetais deletBookDetais(Long id);

}
