package com.example.dto;

import java.time.LocalDate;

public class UserPendingPenaltyDto {
	private Integer id;
	private String name;
	private String number;
	private LocalDate lastborrowdate;
	private Double totalpenalty;
	private Double totalpenlatypending;
	private Double totalpenaltypaid;
	public UserPendingPenaltyDto(Integer id, String name, String number, LocalDate lastborrowdate, Double totalpenalty,
			Double totalpenlatypending, Double totalpenaltypaid) {
		super();
		this.id = id;
		this.name = name;
		this.number = number;
		this.lastborrowdate = lastborrowdate;
		this.totalpenalty = totalpenalty;
		this.totalpenlatypending = totalpenlatypending;
		this.totalpenaltypaid = totalpenaltypaid;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getNumber() {
		return number;
	}
	public void setNumber(String number) {
		this.number = number;
	}
	public LocalDate getLastborrowdate() {
		return lastborrowdate;
	}
	public void setLastborrowdate(LocalDate lastborrowdate) {
		this.lastborrowdate = lastborrowdate;
	}
	public Double getTotalpenalty() {
		return totalpenalty;
	}
	public void setTotalpenalty(Double totalpenalty) {
		this.totalpenalty = totalpenalty;
	}
	public Double getTotalpenlatypending() {
		return totalpenlatypending;
	}
	public void setTotalpenlatypending(Double totalpenlatypending) {
		this.totalpenlatypending = totalpenlatypending;
	}
	public Double getTotalpenaltypaid() {
		return totalpenaltypaid;
	}
	public void setTotalpenaltypaid(Double totalpenaltypaid) {
		this.totalpenaltypaid = totalpenaltypaid;
	}
}
