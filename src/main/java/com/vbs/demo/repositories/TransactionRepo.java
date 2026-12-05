package com.vbs.demo.repositories;

import com.vbs.demo.models.Transactions;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepo extends JpaRepository<Transactions,Integer> {
    List<Transactions> findAllByUserId(int id);
}
