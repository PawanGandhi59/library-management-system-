package com.example.dto;

import java.time.LocalDate;

import com.example.entity.TransactionStatus;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

public class TransactionDto1 {
	private Integer id;
	@NotNull(message = "Return date is required")
	@PastOrPresent(message = "Return date should be in past or present cannot be in future")
	private LocalDate returndate; 
	private TransactionStatus status=TransactionStatus.returned;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public LocalDate getReturndate() {
		return returndate;
	}
	public void setReturndate(LocalDate returndate) {
		this.returndate = returndate;
	}
	public TransactionStatus getStatus() {
		return status;
	}
	public void setStatus(TransactionStatus status) {
		this.status = status;
	}
	
}
