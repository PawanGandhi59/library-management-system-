package com.example.service;

import java.time.LocalDate;
import java.time.Year;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.dto.ApiResponse;
import com.example.dto.PenaltyDto1;
import com.example.dto.UserPendingPenaltyDto;
import com.example.dto.UserPenlatysummaryDto;
import com.example.entity.PenaltyEntity;
import com.example.entity.PenaltyStatus;
import com.example.repository.PenaltyRepo;

import jakarta.transaction.Transactional;

@Service
public class PenaltyService {

    private final PenaltyRepo pr;

    public PenaltyService(PenaltyRepo pr) {
        this.pr = pr;
    }

    @Transactional
    public ApiResponse<PenaltyEntity> payPenaltyByTransaction(PenaltyDto1 pd) {
        Optional<PenaltyEntity> optionalPenalty = pr.findByTransactionid_Id(pd.getTransactionid());

        if (optionalPenalty.isEmpty()) {
            return new ApiResponse<>(false, "Penalty not found for transaction ", null);
        }

        PenaltyEntity penalty = optionalPenalty.get();
        if(penalty.getStatus()==PenaltyStatus.paid) {return new ApiResponse<>(false,"Penalty is already paid no pending amount",null);}

        double newPaid = penalty.getPaidamount() + pd.getPaidamount();

        if (newPaid == penalty.getPenaltyamount()) {
            penalty.setPaidamount(newPaid);
            penalty.setStatus(PenaltyStatus.paid);
            penalty.setPaiddate(pd.getPaiddate());
        } 
        else if(newPaid>penalty.getPenaltyamount()) {
        	Double p=penalty.getPenaltyamount()-penalty.getPaidamount();
        	return new ApiResponse<>(false, "you have to pay "+ p+"and you paid "+pd.getPaidamount(), null);
        }     
        else {
            penalty.setPaidamount(newPaid);
            penalty.setStatus(PenaltyStatus.partially_paid);
        }

        PenaltyEntity saved = pr.save(penalty);
        return new ApiResponse<>(true, "Penalty updated successfully", saved);
    }
    
    public ApiResponse<List<UserPenlatysummaryDto>> find(Integer year,Double amount){
    	int value = Year.now().getValue();
    	if(year>value) { return new ApiResponse<>(false,"Enter correct year",null);}
    	if(amount<=0) {return new ApiResponse<>(false,"Enter correct amount it should be greater than 0",null);}
    	List<UserPenlatysummaryDto> list = pr.finduserswithpenltyabove(year, amount);
    	return new ApiResponse<>(true,"success",list);
    }
    
    public List<UserPendingPenaltyDto> finduserwithpendingpenalty(){
    	return pr.finduserswithpendingpenalty();
    }
 }
