package com.example.dto;

import com.example.entity.UserEntity;

public class UserPenlatysummaryDto {
	private UserEntity userentity;
	private Double penaltyamount;
	public UserPenlatysummaryDto(UserEntity user, Double totalPenalty) {
        this.userentity = user;
        this.penaltyamount = totalPenalty;
    }

	public UserEntity getUserentity() {
		return userentity;
	}
	public void setUserentity(UserEntity userentity) {
		this.userentity = userentity;
	}
	public Double getPenaltyamount() {
		return penaltyamount;
	}
	public void setPenaltyamount(Double penaltyamount) {
		this.penaltyamount = penaltyamount;
	}
}
