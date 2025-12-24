package com.example.dto;

import java.time.LocalDate;

import com.example.entity.UserStatus;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserDto {
	private Integer id;
	@NotBlank(message = "First name is required")
    @Pattern(
        regexp = "^[A-Za-z]+(?:[ .'-][A-Za-z]+)*$",
        message = "First name contains invalid characters"
    )
    @Size(min = 2, max = 100, message = "First name must be between 2 and 100 characters")
	private String fname;
	@NotBlank(message = "Last name is required")
    @Pattern(
        regexp = "^[A-Za-z]+(?:[ .'-][A-Za-z]+)*$",
        message = "Last name contains invalid characters"
    )
    @Size(min = 2, max = 100, message = "Last name must be between 2 and 100 characters")
	private String lname;
	 @NotBlank(message = "Email is required")
	 @Email(message = "Invalid email format")
	private String  email;
	 @NotBlank(message = "Mobile number is required")
	    @Pattern(
	        regexp = "^[6-9]\\d{9}$",
	        message = "Mobile number must be a valid 10-digit Indian number"
	    )
	private String number;
    @NotNull(message = "Date of birth is required")
	@Past(message = "Date of birth must be in the past") 
	private LocalDate dob;
    @PastOrPresent(message = "Membership date cannot be in the future")
	private LocalDate dateofmembership;
	private UserStatus status;
	@NotBlank(message = "Aadhaar number is required")
    @Pattern(
        regexp = "^\\d{12}$",
        message = "Aadhaar must be a 12-digit number"
    )
	private String adhaar;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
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
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getNumber() {
		return number;
	}
	public void setNumber(String number) {
		this.number = number;
	}
	public LocalDate getDob() {
		return dob;
	}
	public void setDob(LocalDate dob) {
		this.dob = dob;
	}
	public LocalDate getDateofmembership() {
		return dateofmembership;
	}
	public void setDateofmembership(LocalDate dateofmembership) {
		this.dateofmembership = dateofmembership;
	}
	public UserStatus getStatus() {
		return status;
	}
	public void setStatus(UserStatus status) {
		this.status = status;
	}
	public String getAdhaar() {
		return adhaar;
	}
	public void setAdhaar(String adhaar) {
		this.adhaar = adhaar;
	}
}
