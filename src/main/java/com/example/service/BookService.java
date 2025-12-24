package com.example.service;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.example.dto.BookDto;
import com.example.entity.BookEntity;
import com.example.entity.BookStatus;
import com.example.repository.BookRepo;

import jakarta.transaction.Transactional;
@Service
public class BookService {
		private BookRepo br;
		private ModelMapper modelmapper;
		public BookService(BookRepo br,ModelMapper modelmapper) {
			this.br=br;
			this.modelmapper=modelmapper;
		}
		public BookDto save(BookDto bookdto) {
			BookEntity be=new BookEntity();
			be.setTitle(bookdto.getTitle());
			be.setFname(bookdto.getFname());
			be.setLname(bookdto.getLname());
			be.setPubdate(bookdto.getPubdate());
			be.setPrice(bookdto.getPrice());
			be.setCategory(bookdto.getCategory());
			be.setTotalcopies(bookdto.getTotalcopies());
			be.setAvailablecopies(bookdto.getTotalcopies());
			BookEntity save = br.save(be);
			BookDto dto = modelmapper.map(save, BookDto.class);
			return dto;
		}
		
		public List<BookDto> getallbooks(){
			List<BookEntity> all = br.findAllByStatus(BookStatus.active);
			return all.stream().map(bookentity->modelmapper.map(bookentity,BookDto.class)).toList();
		}
		
		public Optional<BookDto> getbyid(int id) {
			Optional<BookEntity> byId = br.findById(id);
			return byId.map(se->modelmapper.map(se,BookDto.class));
		}
		@Transactional
		public Optional<BookDto> updatebyid(Integer id,BookDto bd){
			Optional<BookEntity> byId = br.findByIdAndStatus(id,BookStatus.active);
			if(byId.isEmpty()) {return Optional.empty();}
			BookEntity be = byId.get();
			be.setFname(bd.getFname());
			be.setLname(bd.getLname());
			be.setPrice(bd.getPrice());
			be.setTitle(bd.getTitle());
			be.setPubdate(bd.getPubdate());
			be.setCategory(bd.getCategory());
			Integer newtotalcopies = bd.getTotalcopies();
			Integer oldtotalcopies = be.getTotalcopies();
			Integer a=newtotalcopies-oldtotalcopies;
			be.setTotalcopies(bd.getTotalcopies());
			be.setAvailablecopies(be.getAvailablecopies()+a);
			BookEntity save = br.save(be);
		    BookDto map = modelmapper.map(save, BookDto.class);
		    return Optional.of(map);
			
		}
		@Transactional
		public Optional<BookDto>  deletebyid(Integer id){
			Optional<BookEntity> bookdelete = br.findByIdAndStatus(id, BookStatus.active);
			if(bookdelete.isEmpty()) {return Optional.empty();}
			BookEntity book = bookdelete.get();
			book.setStatus(BookStatus.removed);
			BookEntity save = br.save(book);
			BookDto map = modelmapper.map(save, BookDto.class);
			return Optional.of(map);
		}
		
		public List<BookDto> searchBooks(String keyword) {
		    List<BookEntity> books =
		        br.findByTitleContainingIgnoreCaseAndStatus(
		            keyword,
		            BookStatus.active
		        );

		    return books.stream()
		                .map(b -> modelmapper.map(b, BookDto.class))
		                .toList();
		}

}
