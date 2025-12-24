package com.example.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="penalties")
public class PenaltyEntity {
	@Id
	@Column(name="penalty_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@ManyToOne
    @JoinColumn(name = "transaction_id")
	private TransactionEntity transactionid;
	@Column(name="penalty_amount")
	private Double penaltyamount;
	@Column(name="paid_amount")
	private Double paidamount;
	@Column(name="status")
	@Enumerated(EnumType.STRING)
	private PenaltyStatus status;
	@Column(name="created_date")
	private LocalDate createddate;
	@Column(name="paid_date")
	private LocalDate paiddate;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public TransactionEntity getTransactionid() {
		return transactionid;
	}
	public void setTransactionid(TransactionEntity transactionid) {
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
