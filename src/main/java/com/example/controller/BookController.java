package com.example.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PatchExchange;

import com.example.dto.BookDto;
import com.example.entity.BookStatus;
import com.example.repository.BookRepo;
import com.example.service.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/books")
public class BookController {
	private BookService bookService;
	@Autowired
	public BookController(BookService bs) {
		this.bookService=bs;
	}
	@PostMapping("/create")
	public ResponseEntity<BookDto> create(@Valid @RequestBody BookDto bookdto){
		 BookDto save = bookService.save(bookdto);
		 return ResponseEntity.status(HttpStatus.CREATED).body(save);
	}
	
	@GetMapping("/")
	public ResponseEntity<List<BookDto>> getAll(){
		List<BookDto> getallbooks = bookService.getAllbooks();
		return ResponseEntity.status(HttpStatus.OK).body(getallbooks);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<BookDto> get(@PathVariable int id){
		Optional<BookDto> getbyid = bookService.getById(id);
		if(getbyid.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(getbyid.get());
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<BookDto> update(@Valid @PathVariable Integer id,@RequestBody BookDto bd){
		Optional<BookDto> updatebyid = bookService.updateById(id,bd);
		if(updatebyid.isEmpty()) {return ResponseEntity.status(HttpStatus.NOT_FOUND).build();}
		return ResponseEntity.ok(updatebyid.get());
	}
	
	@PatchMapping("/delete/{id}")
	public ResponseEntity<BookDto> delete(@PathVariable Integer id){
		Optional<BookDto> deletebyid = bookService.deleteById(id);
		if(deletebyid.isEmpty()) {return ResponseEntity.status(HttpStatus.NOT_FOUND).build();}
		return ResponseEntity.ok(deletebyid.get());
	}
	
	@GetMapping("/search/{keyword}")
	public ResponseEntity<List<BookDto>> getBooksByKeyword(@PathVariable String keyword){
		List<BookDto> books = bookService.searchBooks(keyword);
		return ResponseEntity.ok(books);
	}
}
