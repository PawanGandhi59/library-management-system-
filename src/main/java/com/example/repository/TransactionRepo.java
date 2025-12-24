package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.TransactionEntity;

public interface TransactionRepo extends JpaRepository<TransactionEntity, Integer> {

}
