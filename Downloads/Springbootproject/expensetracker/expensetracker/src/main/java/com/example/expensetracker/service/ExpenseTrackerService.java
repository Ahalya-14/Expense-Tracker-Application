package com.example.expensetracker.service;

import java.util.List;

import com.example.expensetracker.model.ExpenseTracker;

public interface ExpenseTrackerService {
 
	//create a Expense
	public abstract ExpenseTracker createExpense(ExpenseTracker expenseTracker);
	//read all Expense
	public abstract List<ExpenseTracker> getAllExpenses();
	
	//read a Expense by id
	public abstract ExpenseTracker getExpense(Long expenseId);
	
	//read a Expense by categorey;
 List<ExpenseTracker> getExpense(String category);
	
	//update Expense
	public abstract ExpenseTracker updateExpense(ExpenseTracker expenseTracker,Long expenseId);
	//Delete Expense\
	public abstract void deleteExpense(Long expenseId);
	
	
}
