package my.projects.expense.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import my.projects.expense.dto.ExpenseDto;
import my.projects.expense.entity.Category;
import my.projects.expense.entity.Expense;
import my.projects.expense.exception.CategoryNotFoundException;
import my.projects.expense.exception.ExpenseNotFoundException;
import my.projects.expense.mapper.ExpenseMapper;
import my.projects.expense.repository.CategoryRepository;
import my.projects.expense.repository.ExpenseRepository;
import my.projects.expense.service.ExpenseService;

@Service
public class ExpenseServiceImpl implements ExpenseService{

	private ExpenseRepository expenseRepository;
	private CategoryRepository categoryRepository;
	
	//Constructor Injection	
	public ExpenseServiceImpl(ExpenseRepository expenseRepository, CategoryRepository categoryRepository) {
		super();
		this.expenseRepository = expenseRepository;
		this.categoryRepository = categoryRepository;
	}



	@Override
	public ExpenseDto createExpense(ExpenseDto expenseDto) {
		//Convert ExpenseDto to Expense entity		
		Expense expense =  ExpenseMapper.mapToExpense(expenseDto);
		
		//save Expense entity to ExpenseDto 		
		Expense savedExpense = expenseRepository.save(expense);
		
		//convert saved Expense entity into ExpenseDto
		ExpenseDto responseDto = ExpenseMapper.mapToExpenseDto(savedExpense);
		
		return responseDto;
	}

	@Override
	public ExpenseDto getExpenseById(Long id) {
		Expense expense = expenseRepository.findById(id).orElseThrow(() -> new ExpenseNotFoundException("Expense not found with the Id : " + id));
		ExpenseDto responseDto = ExpenseMapper.mapToExpenseDto(expense);
		return responseDto;
	}

	@Override
	public List<ExpenseDto> getAllExpenses() {
		List<Expense> listExpenses = expenseRepository.findAll();
		List<ExpenseDto> listResponse =  listExpenses.stream()
													 .map((expense) -> ExpenseMapper.mapToExpenseDto(expense))
													 .collect(Collectors.toList());
		
		
		return listResponse;
	}

	@Override
	public ExpenseDto updateExpense(Long id, ExpenseDto expenseDto) {
		Expense expense = expenseRepository.findById(id).orElseThrow(() ->new ExpenseNotFoundException("Expense not found with the Id : " + id));
		
		expense.setAmount(expenseDto.getAmount());
		expense.setExpenseDate(expenseDto.getExpenseDate());
		
		//update category
		if(expenseDto.getCategoryDto() != null) {
			Category category = categoryRepository.findById(expenseDto.getCategoryDto().getId())
							  .orElseThrow(() -> new CategoryNotFoundException("Expense not found with the Id : " + id));
			expense.setCategory(category);
		}
		
		//save updated Entity
		Expense savedExpense = expenseRepository.save(expense);
		//Convert expense entity to ExpenseDto
		ExpenseDto responseDto = ExpenseMapper.mapToExpenseDto(savedExpense);
		
		return responseDto;
	}



	@Override
	public void deleteExpenseById(Long id) {
		
		Expense expense = expenseRepository.findById(id)
										   .orElseThrow(() -> new ExpenseNotFoundException("Expense not found with the Id : " + id));
		expenseRepository.delete(expense);
	}

}
