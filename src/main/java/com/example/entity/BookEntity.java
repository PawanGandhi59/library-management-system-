package com.example.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "books")
public class BookEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "book_id")
	private Integer id;
	@Column(name = "book_title")
	private String title;
	@Column(name="author_first_name")
	private String fname;
	@Column(name="author_last_name")
	private String lname;
	@Column(name="date_of_publication")
	private LocalDate pubdate;
	public BookEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	public BookEntity(String title, String fname, String lname, LocalDate pubdate, Double price, String category,
			Integer totalcopies, Integer availablecopies) {
		super();
		this.title = title;
		this.fname = fname;
		this.lname = lname;
		this.pubdate = pubdate;
		this.price = price;
		this.category = category;
		this.totalcopies = totalcopies;
		this.availablecopies = availablecopies;
	}
	@Column(name="book_price")
	private Double price;
	@Column(name="category")
	private String category;
	@Column(name="total_copies")
	private Integer totalcopies;
	@Column(name="available_copies")
	private Integer availablecopies;
	@Enumerated(EnumType.STRING)
	@Column(name = "status")
	private BookStatus status = BookStatus.ACTIVE;

	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getFname() {
		return fname;
	}
	public void setFname(String fname) {
		this.fname = fname;
	}
	public String getLname() {
		return lname;
	}
	public void setLname(String lname) {
		this.lname = lname;
	}
	public LocalDate getPubdate() {
		return pubdate;
	}
	public void setPubdate(LocalDate pubdate) {
		this.pubdate = pubdate;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public Integer getTotalcopies() {
		return totalcopies;
	}
	public void setTotalcopies(Integer totalcopies) {
		this.totalcopies = totalcopies;
	}
	public Integer getAvailablecopies() {
		return availablecopies;
	}
	public void setAvailablecopies(Integer availablecopies) {
		this.availablecopies = availablecopies;
	}
	public BookStatus getStatus() {
		return status;
	}
	public void setStatus(BookStatus status) {
		this.status = status;
	}
	
}
