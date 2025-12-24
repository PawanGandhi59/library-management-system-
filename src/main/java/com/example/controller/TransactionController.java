package com.example.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.ApiResponse;
import com.example.dto.TransactionDto;
import com.example.dto.TransactionDto1;
import com.example.service.TransactionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
	private TransactionService ts;
	@Autowired
	public TransactionController(TransactionService ts) {
		this.ts=ts;
	}
	@PostMapping("/issuebook")
	public ResponseEntity<ApiResponse<TransactionDto>> issuebook(@Valid @RequestBody TransactionDto td){
		ApiResponse<TransactionDto> issuebook = ts.issuebook(td);
		if(!issuebook.isSuccess()) {return ResponseEntity.badRequest().body(issuebook);}
		return ResponseEntity.status(HttpStatus.CREATED).body(issuebook);
	}
	
	@PutMapping("/returnbook")
	public ResponseEntity<ApiResponse<TransactionDto>> returnbook(@Valid @RequestBody TransactionDto1 td){
		ApiResponse<TransactionDto> returnbook = ts.returnbook(td);
		if(!returnbook.isSuccess()) {return ResponseEntity.badRequest().body(returnbook);}
		return ResponseEntity.status(HttpStatus.OK).body(returnbook);
	}
}
