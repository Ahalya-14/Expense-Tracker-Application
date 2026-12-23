package com.example.expensetracker.service;
// import com.example.expensetracker.repo.ExpenseTrackerRepo;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
// import org.springframework.web.bind.annotation.GetMapping;

import com.example.expensetracker.model.ExpenseTracker;
import com.example.expensetracker.repo.ExpenseTrackerRepo;

//implementing business logics in controller layer
@Service

public class ExpenseTrackerServiceImpl implements ExpenseTrackerService {
	@Autowired
	ExpenseTrackerRepo expenseTrackerRepo;
	
	@Override
	public ExpenseTracker createExpense(ExpenseTracker expenseTracker) {
		// TODO Auto-generated method stub
		return expenseTrackerRepo.save(expenseTracker);// insertion
	}
	

	@Override
	
	public List<ExpenseTracker> getAllExpenses() {
		//  TODO Auto-generated method stub
		return  expenseTrackerRepo.findAll();// reading all the rows
	}

	@Override
	public ExpenseTracker getExpense(Long expenseId) {
		// TODO Auto-generated method stub
		return expenseTrackerRepo.findById(expenseId).get();//read the expense based on id
	}

	@Override
		public List<ExpenseTracker> getExpense(String category) {
			// TODO Auto-generated method stub
			return expenseTrackerRepo.findByCategory(category);
		}

	@Override
	public ExpenseTracker updateExpense(ExpenseTracker expenseTracker, Long expenseId) {
		ExpenseTracker dbExpenseTracker =getExpense(expenseId);
		dbExpenseTracker.setAmount(expenseTracker.getAmount());
		dbExpenseTracker.setCategory(expenseTracker.getCategory());
		dbExpenseTracker.setDescription(expenseTracker.getDescription());
		dbExpenseTracker.setLocation(expenseTracker.getLocation());
		dbExpenseTracker.setMerchantName(expenseTracker.getMerchantName());
		dbExpenseTracker.setPaymentMode(expenseTracker.getPaymentMode());
		dbExpenseTracker.setTitle(expenseTracker.getTitle());
		return expenseTrackerRepo.save(dbExpenseTracker);
	}

	@Override
	public void deleteExpense(Long expenseId) {
		// TODO Auto-generated method stub
		expenseTrackerRepo.deleteById(expenseId);		
	}

}
