package com.example.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

public class PenaltyDto1 {
	@NotNull(message = "Transaction id is required")
	@Positive(message = "Transaction id should be a positive digit")
	private Integer transactionid;
	@NotNull(message = "Paid amount is required")
	@Positive(message = "Paid amount should be a positive number")
	private Double paidamount;
	@NotNull(message = "Paid date is required")
	@PastOrPresent(message = "Paid date cannot be in future")
	private LocalDate paiddate;
	public Integer getTransactionid() {
		return transactionid;
	}
	public void setTransactionid(Integer transactionid) {
		this.transactionid = transactionid;
	}
	public Double getPaidamount() {
		return paidamount;
	}
	public void setPaidamount(Double paidamount) {
		this.paidamount = paidamount;
	}
	public LocalDate getPaiddate() {
		return paiddate;
	}
	public void setPaiddate(LocalDate paiddate) {
		this.paiddate = paiddate;
	}
}
