package com.karthik.financetracker.controller;

import com.karthik.financetracker.model.Expense;
import com.karthik.financetracker.service.EmailService;
import com.karthik.financetracker.service.ExpenseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @Autowired
    private EmailService emailService;

    // Add Expense
    @PostMapping
    public Expense addExpense(@RequestBody Expense expense){
        return expenseService.addExpense(expense);
    }

    // Get All Expenses
    @GetMapping
    public List<Expense> getExpenses(){
        return expenseService.getExpenses();
    }

    // Get Expenses by Category
    @GetMapping("/category/{category}")
    public List<Expense> getExpensesByCategory(
            @PathVariable String category){

        return expenseService.getExpensesByCategory(category);
    }

    // Delete Expense
    @DeleteMapping("/{id}")
    public void deleteExpense(@PathVariable Long id){
        expenseService.deleteExpense(id);
    }

    // Export Expenses to Email
    @PostMapping("/export")
    public String exportExpenses() {

        List<Expense> expenses =
                expenseService.getExpenses();

        emailService.sendExpenseReport(
                "karthikpalanivel22022005@gmail.com",
                expenses
        );

        return "Expense report sent successfully!";
    }
}