package com.example.dto;

import java.time.LocalDate;

import com.example.entity.PenaltyStatus;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PenaltyDto {
	private Integer id;
	@NotNull(message = "Transaction id is required")
	@Positive(message = "Transaction id should be a positive digit")
	private Integer transactionid;
	private Double penaltyamount;
	@NotNull(message = "Paid amount is required")
	@Positive(message = "Paid amount should be a positive number")
	private Double paidamount;
	@NotNull(message = "Penalty status is required")
	private PenaltyStatus status;
	private LocalDate createddate;
	@NotNull(message = "Paid date is required")
	@Positive(message = "Paid amount should be positive number")
	private LocalDate paiddate;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Integer getTransactionid() {
		return transactionid;
	}
	public void setTransactionid(Integer transactionid) {
		this.transactionid = transactionid;
	}
	public Double getPenaltyamount() {
		return penaltyamount;
	}
	public void setPenaltyamount(Double penaltyamount) {
		this.penaltyamount = penaltyamount;
	}
	public Double getPaidamount() {
		return paidamount;
	}
	public void setPaidamount(Double paidamount) {
		this.paidamount = paidamount;
	}
	public PenaltyStatus getStatus() {
		return status;
	}
	public void setStatus(PenaltyStatus status) {
		this.status = status;
	}
	public LocalDate getCreateddate() {
		return createddate;
	}
	public void setCreateddate(LocalDate createddate) {
		this.createddate = createddate;
	}
	public LocalDate getPaiddate() {
		return paiddate;
	}
	public void setPaiddate(LocalDate paiddate) {
		this.paiddate = paiddate;
	}
}
