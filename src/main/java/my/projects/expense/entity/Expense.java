package my.projects.expense.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "expenses")
public class Expense {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "amount", nullable = false)
	private BigDecimal amount;
	@Column(name = "expense_date", nullable = false)
	private LocalDate expenseDate;
	
	//many to one relationship - many expenses belongs to one category
	@ManyToOne
	@JoinColumn(name= "category_id", nullable = false) // foreign key in expense table.
	private Category category;
	
	//No args constructor
	public Expense() {
		super();
	}

	//All args constructor
	public Expense(long id, BigDecimal amount, LocalDate expenseDate, Category category) {
		super();
		this.id = id;
		this.amount = amount;
		this.expenseDate = expenseDate;
		this.category = category;
	}

	//Getters and Setters
	public long getId() {
		return id;
	}

	public void setId(long id) {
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

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	
}
