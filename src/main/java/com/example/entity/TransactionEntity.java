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
@Table(name="transactions")
public class TransactionEntity {
	@Id
	@Column(name="transaction_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@ManyToOne
	@JoinColumn(name = "book_id")
	private BookEntity book;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;
    @Column(name="issue_date")
    private LocalDate issuedate;
    @Column(name="due_date")
	private LocalDate duedate;
    @Column(name="return_date")
	private LocalDate returndate;
    @Column(name="late_fee")
	private Double latefee=0.00;
//    @Column(name="issued_copies")
//	private Integer issuedcopies;
    @Column(name="transaction_status")
    @Enumerated(EnumType.STRING)
	private TransactionStatus status=TransactionStatus.ISSUED;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public BookEntity getBook() {
		return book;
	}
	public void setBook(BookEntity book) {
		this.book = book;
	}
	public UserEntity getUser() {
		return user;
	}
	public void setUser(UserEntity user) {
		this.user = user;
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
