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
	private BookService bs;
	@Autowired
	public BookController(BookService bs) {
		this.bs=bs;
	}
	@PostMapping("/create")
	public ResponseEntity<BookDto> create(@Valid @RequestBody BookDto bookdto){
		 BookDto save = bs.save(bookdto);
		 return ResponseEntity.status(HttpStatus.CREATED).body(save);
	}
	
	@GetMapping("/getallbooks")
	public ResponseEntity<List<BookDto>> getall(){
		List<BookDto> getallbooks = bs.getallbooks();
		return ResponseEntity.status(HttpStatus.OK).body(getallbooks);
	}
	
	@GetMapping("/getbyid/{id}")
	public ResponseEntity<BookDto> get(@PathVariable int id){
		Optional<BookDto> getbyid = bs.getbyid(id);
		if(getbyid.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(getbyid.get());
	}
	
	@PutMapping("/updatebyid/{id}")
	public ResponseEntity<BookDto> update(@Valid @PathVariable Integer id,@RequestBody BookDto bd){
		Optional<BookDto> updatebyid = bs.updatebyid(id,bd);
		if(updatebyid.isEmpty()) {return ResponseEntity.status(HttpStatus.NOT_FOUND).build();}
		return ResponseEntity.ok(updatebyid.get());
	}
	
	@PatchMapping("/deletebyid/{id}")
	public ResponseEntity<BookDto> delete(@PathVariable Integer id){
		Optional<BookDto> deletebyid = bs.deletebyid(id);
		if(deletebyid.isEmpty()) {return ResponseEntity.status(HttpStatus.NOT_FOUND).build();}
		return ResponseEntity.ok(deletebyid.get());
	}
	
	@GetMapping("/getbookscontainingkeyword/{keyword}")
	public ResponseEntity<List<BookDto>> getbooksbykeyword(@PathVariable String keyword){
		List<BookDto> books = bs.searchBooks(keyword);
		return ResponseEntity.ok(books);
	}
}
