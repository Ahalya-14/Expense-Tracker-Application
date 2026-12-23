package com.example.expensetracker.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

import java.math.BigDecimal;

@Entity
@Table(name="expensetracker")
@Getter
@Setter
public class ExpenseTracker {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	Long expenseId;
	String title;
	String description;
	BigDecimal amount;
	String category;
	String paymentMode;
	LocalDate expenseDate;
	String merchantName;
	String location;
	
	
	
	

}
