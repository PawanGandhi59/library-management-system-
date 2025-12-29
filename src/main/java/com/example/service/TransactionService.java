package com.example.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.controller.UserController;
import com.example.dto.ApiResponse;
import com.example.dto.TransactionDto;
import com.example.dto.TransactionDto1;
import com.example.entity.BookEntity;
import com.example.entity.BookStatus;
import com.example.entity.PenaltyEntity;
import com.example.entity.PenaltyStatus;
import com.example.entity.TransactionEntity;
import com.example.entity.TransactionStatus;
import com.example.entity.UserEntity;
import com.example.entity.UserStatus;
import com.example.repository.BookRepo;
import com.example.repository.PenaltyRepo;
import com.example.repository.TransactionRepo;
import com.example.repository.UserRepo;

import jakarta.transaction.Transactional;

@Service
public class TransactionService {
	private TransactionRepo transactionRepository;
	private UserRepo userRepository;
	private BookRepo bookRepository;
	private PenaltyRepo penaltyRepository;
	private ModelMapper modelmapper;
	public TransactionService(TransactionRepo tr,UserRepo ur,BookRepo br,PenaltyRepo pr,ModelMapper modelmapper) {
		this.transactionRepository=tr;
		this.bookRepository=br;
		this.userRepository=ur;
		this.penaltyRepository=pr;
		this.modelmapper=modelmapper;
	}
	@Transactional
	public ApiResponse<TransactionDto> issueBook(TransactionDto transactionDto) {
		LocalDate duedate = transactionDto.getDuedate();
		LocalDate issuedate = transactionDto.getIssuedate();
		if(duedate.isBefore(issuedate)) {return new ApiResponse<>(false,"Due date cannot be before issue date",null);}
		Optional<BookEntity> bookstatus = bookRepository.findByIdAndStatus(transactionDto.getBookid(),BookStatus.ACTIVE);
		if(bookstatus.isEmpty()) {return new ApiResponse<>(false,"Book not found",null);}
		BookEntity bookEntity = bookstatus.get();
		if(bookEntity.getAvailablecopies()<=0) {return new ApiResponse<>(false,"Not enough copies",null);}
		Optional<UserEntity> userstatus = userRepository.findByIdAndStatus(transactionDto.getUserid(),UserStatus.ACTIVE);
		if(userstatus.isEmpty()) {return new ApiResponse<>(false,"User not found",null);}
		TransactionEntity te=new TransactionEntity();
		te.setBook(bookEntity);
		te.setDuedate(transactionDto.getDuedate());
		te.setIssuedate(transactionDto.getIssuedate());
		//te.setIssuedcopies(td.getIssuedcopies());
		te.setLatefee(transactionDto.getLatefee());
		te.setUser(userstatus.get());
		bookEntity.setAvailablecopies(bookEntity.getAvailablecopies()-1);
		TransactionEntity save = transactionRepository.save(te);
		bookRepository.save(bookEntity);
		TransactionDto tdo=new TransactionDto();
		tdo.setId(save.getId());
	    tdo.setBookid(transactionDto.getBookid());
	    tdo.setUserid(transactionDto.getUserid());
	    tdo.setIssuedate(save.getIssuedate());
	    tdo.setDuedate(save.getDuedate());
	    tdo.setReturndate(save.getReturndate());
	   // tdo.setIssuedcopies(save.getIssuedcopies());
	    tdo.setLatefee(save.getLatefee());
	    tdo.setStatus(save.getStatus());
	    System.out.println(tdo);
		return new ApiResponse<>(true,"Book Issued successfully",tdo);
	}
	
	@Transactional
	public ApiResponse<TransactionDto> returnBook(TransactionDto1 transactionDto1){
		Optional<TransactionEntity> byId = transactionRepository.findById(transactionDto1.getId());
		if(byId.isEmpty()) {return new ApiResponse<>(false,"Transaction not found",null);}
		TransactionEntity transactionentity = byId.get();
		if(transactionentity.getStatus()==TransactionStatus.RETURNED) {return new ApiResponse<>(false,"Book already returned",null);}
		LocalDate returndate = transactionDto1.getReturndate();
		LocalDate issuedate = transactionentity.getIssuedate();
		if(returndate.isBefore(issuedate)) {return new ApiResponse<>(false,"Return date cannot be before issue date",null);}
		transactionentity.setReturndate(transactionDto1.getReturndate());
		transactionentity.setStatus(transactionDto1.getStatus());
		long daysLate = ChronoUnit.DAYS.between(transactionentity.getDuedate(), transactionDto1.getReturndate());
	    double lateFee = (daysLate > 0) ? daysLate * 20.0 : 0.0;
	    transactionentity.setLatefee(lateFee);
	    TransactionEntity save = transactionRepository.save(transactionentity);
	    BookEntity book = transactionentity.getBook();
	    book.setAvailablecopies(book.getAvailablecopies()+1);
	    bookRepository.save(book);
	    if(lateFee>0) {
	    	PenaltyEntity entity=new PenaltyEntity();
	    	entity.setCreateddate(transactionDto1.getReturndate());
	    	entity.setPenaltyamount(lateFee);
	    	entity.setStatus(PenaltyStatus.UNPAID);
	    	entity.setTransactionid(save);
	    	entity.setPaidamount(0.00);
	    	penaltyRepository.save(entity);
	    }
	    TransactionDto tdo=new TransactionDto();
	    tdo.setId(save.getId());
	    tdo.setBookid(book.getId());
	    tdo.setUserid(save.getUser().getId());
	    tdo.setIssuedate(save.getIssuedate());
	    tdo.setDuedate(save.getDuedate());
	    tdo.setReturndate(save.getReturndate());
	    //tdo.setIssuedcopies(save.getIssuedcopies());
	    tdo.setLatefee(save.getLatefee());
	    tdo.setStatus(save.getStatus());
	    System.out.println(tdo);
    	return new ApiResponse<>(true,"Book returned successfully",tdo);
	}
}
