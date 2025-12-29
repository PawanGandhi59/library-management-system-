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

    private final PenaltyRepo penaltyRepository;

    public PenaltyService(PenaltyRepo pr) {
        this.penaltyRepository = pr;
    }

    @Transactional
    public ApiResponse<PenaltyEntity> payPenaltyByTransaction(PenaltyDto1 penaltyDto1) {
        Optional<PenaltyEntity> optionalPenalty = penaltyRepository.findByTransactionid_Id(penaltyDto1.getTransactionid());

        if (optionalPenalty.isEmpty()) {
            return new ApiResponse<>(false, "Penalty not found for transaction ", null);
        }

        PenaltyEntity penalty = optionalPenalty.get();
        if(penalty.getStatus()==PenaltyStatus.PAID) {return new ApiResponse<>(false,"Penalty is already paid no pending amount",null);}

        double newPaid = penalty.getPaidamount() + penaltyDto1.getPaidamount();

        if (newPaid == penalty.getPenaltyamount()) {
            penalty.setPaidamount(newPaid);
            penalty.setStatus(PenaltyStatus.PAID);
            penalty.setPaiddate(penaltyDto1.getPaiddate());
        } 
        else if(newPaid>penalty.getPenaltyamount()) {
        	Double totalPendingPenalty=penalty.getPenaltyamount()-penalty.getPaidamount();
        	return new ApiResponse<>(false, "you have to pay "+ totalPendingPenalty+"and you paid "+penaltyDto1.getPaidamount(), null);
        }     
        else {
            penalty.setPaidamount(newPaid);
            penalty.setStatus(PenaltyStatus.PARTIALLY_PAID);
        }

        PenaltyEntity saved = penaltyRepository.save(penalty);
        return new ApiResponse<>(true, "Penalty updated successfully", saved);
    }
    
    public ApiResponse<List<UserPenlatysummaryDto>> find(Integer year,Double amount){
    	int value = Year.now().getValue();
    	if(year>value) { return new ApiResponse<>(false,"Enter correct year",null);}
    	if(amount<=0) {return new ApiResponse<>(false,"Enter correct amount it should be greater than 0",null);}
    	List<UserPenlatysummaryDto> list = penaltyRepository.finduserswithpenltyabove(year, amount);
    	return new ApiResponse<>(true,"success",list);
    }
    
    public List<UserPendingPenaltyDto> findUserWithPendingPenalty(){
    	return penaltyRepository.finduserswithpendingpenalty();
    }
 }
