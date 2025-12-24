package com.example.dto;

import java.time.LocalDate;

import com.example.entity.BookStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public class BookDto {
	private Integer id;
	@NotBlank(message="Book title is required")
	@Pattern(regexp = "[a-zA-Z0-9 .,'\"!?&:;()\\-/]+",message="Book title should be in proper format")
	private String title;
	@NotBlank(message = "Author first name is required")
	@Pattern(regexp ="^[A-Za-z]+(?:[ .'-][A-Za-z]+)*$",message = "First name should be in proper format")
	private String fname;
	@NotBlank(message = "Author last name is required")
	@Pattern(regexp = "^[A-Za-z]+(?:[ .'-][A-Za-z]+)*$",message = "Last name should be in proper format")
	private String lname;
	@PastOrPresent(message="Publish date should not be in future")
	@NotNull(message="Publish date is required")
	private LocalDate pubdate;
    @NotNull(message = "Price is required")
    @Positive(message = "Price must be greater than zero")
	private Double price;
    @NotBlank(message = "Category is required")
	private String category;
    @NotNull(message = "Total copies is required")
    @Positive(message = "Total copies must be greater than zero")
	private Integer totalcopies;
	private Integer availablecopies;
	private BookStatus status;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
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
}
