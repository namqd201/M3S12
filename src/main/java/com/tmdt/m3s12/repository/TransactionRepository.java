package com.tmdt.m3s12.repository;

import com.tmdt.m3s12.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}