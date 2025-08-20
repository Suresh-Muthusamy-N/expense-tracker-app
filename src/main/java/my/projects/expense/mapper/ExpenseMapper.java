package my.projects.expense.mapper;

import my.projects.expense.dto.CategoryDto;
import my.projects.expense.dto.ExpenseDto;
import my.projects.expense.entity.Category;
import my.projects.expense.entity.Expense;

public class ExpenseMapper {
	
	//Map Expense Entity to ExpenseDto
	public static ExpenseDto mapToExpenseDto(Expense expense) {
		ExpenseDto expenseDto = new ExpenseDto();
		
		expenseDto.setId(expense.getId());
		expenseDto.setAmount(expense.getAmount());
		expenseDto.setExpenseDate(expense.getExpenseDate());
		expenseDto.setCategoryDto(new CategoryDto(expense.getCategory().getId(),
												  expense.getCategory().getName()));
		
		return expenseDto;
	}
	
	//Map ExpenseDto Entity to Expense
	public static Expense mapToExpense(ExpenseDto expenseDto) {
		Expense expense = new Expense();
		
//		expense.setId(expenseDto.getId());
		expense.setAmount(expenseDto.getAmount());
		expense.setExpenseDate(expenseDto.getExpenseDate());
		expense.setCategory(new Category(expenseDto.getCategoryDto().getId(),
										 expenseDto.getCategoryDto().getName()));
		
		return expense;
	}

}
