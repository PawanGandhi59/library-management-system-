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
		private BookRepo bookRepository;
		private ModelMapper modelmapper;
		public BookService(BookRepo br,ModelMapper modelmapper) {
			this.bookRepository=br;
			this.modelmapper=modelmapper;
		}
		public BookDto save(BookDto bookdto) {
//			BookEntity be=new BookEntity();
//			be.setTitle(bookdto.getTitle());
//			be.setFname(bookdto.getFname());
//			be.setLname(bookdto.getLname());
//			be.setPubdate(bookdto.getPubdate());
//			be.setPrice(bookdto.getPrice());
//			be.setCategory(bookdto.getCategory());
//			be.setTotalcopies(bookdto.getTotalcopies());
			BookEntity bookEntity = modelmapper.map(bookdto, BookEntity.class);
			bookEntity.setAvailablecopies(bookdto.getTotalcopies());
			BookEntity save = bookRepository.save(bookEntity);
			BookDto dto = modelmapper.map(save, BookDto.class);
			return dto;
		}
		
		public List<BookDto> getAllbooks(){
			List<BookEntity> all = bookRepository.findAllByStatus(BookStatus.ACTIVE);
			return all.stream().map(bookentity->modelmapper.map(bookentity,BookDto.class)).toList();
		}
		
		public Optional<BookDto> getById(int id) {
			Optional<BookEntity> byId = bookRepository.findById(id);
			return byId.map(se->modelmapper.map(se,BookDto.class));
		}
		@Transactional
		public Optional<BookDto> updateById(Integer id,BookDto bookDto){
			Optional<BookEntity> byId = bookRepository.findByIdAndStatus(id,BookStatus.ACTIVE);
			if(byId.isEmpty()) {return Optional.empty();}
			BookEntity be = byId.get();
			be.setFname(bookDto.getFname());
			be.setLname(bookDto.getLname());
			be.setPrice(bookDto.getPrice());
			be.setTitle(bookDto.getTitle());
			be.setPubdate(bookDto.getPubdate());
			be.setCategory(bookDto.getCategory());
			Integer newtotalcopies = bookDto.getTotalcopies();
			Integer oldtotalcopies = be.getTotalcopies();
			Integer difference=newtotalcopies-oldtotalcopies;
			be.setTotalcopies(bookDto.getTotalcopies());
			be.setAvailablecopies(be.getAvailablecopies()+difference);
			BookEntity save = bookRepository.save(be);
		    BookDto map = modelmapper.map(save, BookDto.class);
		    return Optional.of(map);
			
		}
		@Transactional
		public Optional<BookDto>  deleteById(Integer id){
			Optional<BookEntity> bookdelete = bookRepository.findByIdAndStatus(id, BookStatus.ACTIVE);
			if(bookdelete.isEmpty()) {return Optional.empty();}
			BookEntity book = bookdelete.get();
			book.setStatus(BookStatus.REMOVED);
			BookEntity save = bookRepository.save(book);
			BookDto map = modelmapper.map(save, BookDto.class);
			return Optional.of(map);
		}
		
		public List<BookDto> searchBooks(String keyword) {
		    List<BookEntity> books =
		    		bookRepository.findByTitleContainingIgnoreCaseAndStatus(
		            keyword,
		            BookStatus.ACTIVE
		        );

		    return books.stream()
		                .map(b -> modelmapper.map(b, BookDto.class))
		                .toList();
		}

}
