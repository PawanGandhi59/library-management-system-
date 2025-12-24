package com.example.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.BookEntity;
import com.example.entity.BookStatus;

public interface BookRepo extends JpaRepository<BookEntity,Integer> {

	Optional<BookEntity> findByIdAndStatus(Integer id, BookStatus active);
	List<BookEntity> findAllByStatus(BookStatus bs);
	 List<BookEntity> findByTitleContainingIgnoreCaseAndStatus(String keyword,BookStatus status);
}
