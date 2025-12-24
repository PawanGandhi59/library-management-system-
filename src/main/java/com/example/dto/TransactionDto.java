package com.example.dto;

import java.time.LocalDate;

import com.example.entity.TransactionStatus;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

public class TransactionDto {
	private Integer id;
	@NotNull(message = "Book ID is required")
	@Positive(message = "Book id should be a positive number")
	private Integer bookid;
	@NotNull(message = "User ID is required")
	@Positive(message = "User id should be a positive number")
	private Integer userid;
	@NotNull(message="Issue date is required")
	@PastOrPresent(message = "Issue date should be in past or present cannot be in future")
	private LocalDate issuedate;
	@NotNull(message="Due date is required")
	//@FutureOrPresent(message = "Due date cannot be in past")
	private LocalDate duedate;
	@PastOrPresent(message = "Return date should be in past or present cannot be in future")
	private LocalDate returndate; 
	private Double latefee;
//	@NotNull(message = "Issued copies is required")
//	@Positive(message="Issude copies number should be a positive number and not 0")
//	private Integer issuedcopies;
	private TransactionStatus status;
	public Integer getId() {
		return id;
	}
	@Override
	public String toString() {
		return "TransactionDto [id=" + id + ", bookid=" + bookid + ", userid=" + userid + ", issuedate=" + issuedate
				+ ", duedate=" + duedate + ", returndate=" + returndate + ", latefee=" + latefee  + ", status=" + status + "]";
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Integer getBookid() {
		return bookid;
	}
	public void setBookid(Integer bookid) {
		this.bookid = bookid;
	}
	public Integer getUserid() {
		return userid;
	}
	public void setUserid(Integer userid) {
		this.userid = userid;
	}
	public LocalDate getIssuedate() {
		return issuedate;
	}
	public void setIssuedate(LocalDate issuedate) {
		this.issuedate = issuedate;
	}
	public LocalDate getDuedate() {
		return duedate;
	}
	public void setDuedate(LocalDate duedate) {
		this.duedate = duedate;
	}
	public LocalDate getReturndate() {
		return returndate;
	}
	public void setReturndate(LocalDate returndate) {
		this.returndate = returndate;
	}
	public Double getLatefee() {
		return latefee;
	}
	public void setLatefee(Double latefee) {
		this.latefee = latefee;
	}
//	public Integer getIssuedcopies() {
//		return issuedcopies;
//	}
//	public void setIssuedcopies(Integer issuedcopies) {
//		this.issuedcopies = issuedcopies;
//	}
	public TransactionStatus getStatus() {
		return status;
	}
	public void setStatus(TransactionStatus status) {
		this.status = status;
	}
}
