package com.karthik.financetracker.service;

import com.karthik.financetracker.model.Expense;
import com.karthik.financetracker.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    public Expense addExpense(Expense expense){
        return expenseRepository.save(expense);
    }

    public List<Expense> getExpenses(){
        return expenseRepository.findAll();
    }

    public List<Expense> getExpensesByCategory(String category){
        return expenseRepository.findByCategory(category);
    }

    public void deleteExpense(Long id){
        expenseRepository.deleteById(id);
    }
}