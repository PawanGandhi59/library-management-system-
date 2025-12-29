package com.example.controller;

import java.time.Year;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.ApiResponse;
import com.example.dto.PenaltyDto1;
import com.example.dto.UserPendingPenaltyDto;
import com.example.dto.UserPenlatysummaryDto;
import com.example.entity.PenaltyEntity;
import com.example.service.PenaltyService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/penalties")
public class PenaltyController {

    private final PenaltyService penaltyService;

    public PenaltyController(PenaltyService ps) {
        this.penaltyService = ps;
    }

    @PutMapping("/payment")
    public ResponseEntity<ApiResponse<PenaltyEntity>> payPenalty(@Valid @RequestBody PenaltyDto1 pd) {
        ApiResponse<PenaltyEntity> response = penaltyService.payPenaltyByTransaction(pd);

        if (!response.isSuccess()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/users/{year}/{amount}")
    public ResponseEntity<ApiResponse<List<UserPenlatysummaryDto>>> getUsers(@PathVariable Integer year,@PathVariable Double amount){
    	ApiResponse<List<UserPenlatysummaryDto>> list = penaltyService.find(year, amount);
    	if(!list.isSuccess()) { return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(list);} 
    	return ResponseEntity.ok(list);
    }
    
    @GetMapping("/users/pending")
    public ResponseEntity<List<UserPendingPenaltyDto>> getUsersWithPendingPenalty(){
    	List<UserPendingPenaltyDto> list = penaltyService.findUserWithPendingPenalty();
    	return ResponseEntity.ok(list);
    }
}
