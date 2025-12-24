package com.example.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.entity.UserEntity;
import com.example.entity.UserStatus;

public interface UserRepo extends JpaRepository<UserEntity,Integer> {
	List<UserEntity> findAllByStatus(UserStatus status);
	Optional<UserEntity>findByIdAndStatus(Integer id,UserStatus status);
	@Query("select u from UserEntity u where u.id not in (select t.user.id from TransactionEntity t where t.issuedate>:date)")
	List<UserEntity> findinactiveusersbymonth(LocalDate date);
	
	@Query("select u from UserEntity u where u.id not in (select t.user.id from TransactionEntity t)")
	List<UserEntity> findnobookissueusers();
}
