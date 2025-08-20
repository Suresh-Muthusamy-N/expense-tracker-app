package my.projects.expense.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
		description = " Category Dto (Data Transfer Object) to transfer the data between client and server"
		)
public class ExpenseDto {

	private Long id;
	@Schema(
			description = "Expense amount"
			)
	private BigDecimal amount;
	@Schema(
			description = "Expense Date"
			)
	private LocalDate expenseDate;
	@Schema(
			description = "Associated Expense Category"
			)
	private CategoryDto categoryDto;
	
	//No args constructor
	public ExpenseDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	//All args constructor
	public ExpenseDto(Long id, BigDecimal amount, LocalDate expenseDate, CategoryDto categoryDto) {
		super();
		this.id = id;
		this.amount = amount;
		this.expenseDate = expenseDate;
		this.categoryDto = categoryDto;
	}

	//Getters and Setters
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public LocalDate getExpenseDate() {
		return expenseDate;
	}

	public void setExpenseDate(LocalDate expenseDate) {
		this.expenseDate = expenseDate;
	}

	public CategoryDto getCategoryDto() {
		return categoryDto;
	}

	public void setCategoryDto(CategoryDto categoryDto) {
		this.categoryDto = categoryDto;
	}
	
	
}
