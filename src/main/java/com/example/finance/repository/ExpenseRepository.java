package com.example.finance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.finance.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long>
{

}
