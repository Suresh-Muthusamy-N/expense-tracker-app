package my.projects.expense.service;

import java.util.List;

import my.projects.expense.dto.ExpenseDto;

public interface ExpenseService {

	ExpenseDto createExpense(ExpenseDto expenseDto);
	
	ExpenseDto getExpenseById(Long id);
	
	List<ExpenseDto> getAllExpenses();
	
	ExpenseDto updateExpense(Long id, ExpenseDto expenseDto);
	
	void deleteExpenseById(Long id);
}
