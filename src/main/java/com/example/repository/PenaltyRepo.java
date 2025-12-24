package com.example.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.dto.UserPendingPenaltyDto;
import com.example.dto.UserPenlatysummaryDto;
import com.example.entity.PenaltyEntity;

public interface PenaltyRepo extends JpaRepository<PenaltyEntity, Integer> {
	 Optional<PenaltyEntity> findByTransactionid_Id(Integer transactionId);
	 @Query(" select new com.example.dto.UserPenlatysummaryDto(p.transactionid.user, sum(p.penaltyamount))"
	 		+ " from PenaltyEntity p "
	 		+ "where year(p.createddate)=:year "
	 		+ "group by p.transactionid.user "
	 		+ "having sum(p.penaltyamount)>:amount ")
	 List<UserPenlatysummaryDto>finduserswithpenltyabove(int year,Double amount);
	 
	 @Query("select new com.example.dto.UserPendingPenaltyDto( "
	 		+ "u.id, "
	 		+ "concat(u.fname,u.lname), "
	 		+ "u.number, "
	 		+ "max(t.issuedate), "
	 		+ "sum(p.penaltyamount), "
	 		+ "sum(p.paidamount), "
	 		+ "sum(p.penaltyamount) - sum(p.paidamount)) "
	 		+ "from PenaltyEntity p "
	 		+ "join p.transactionid t "
	 		+ "join t.user u "
	 		+ "group by u.id "
	 		+ "having sum(p.penaltyamount)-sum(p.paidamount)>0 ")
	 List<UserPendingPenaltyDto> finduserswithpendingpenalty();
}
