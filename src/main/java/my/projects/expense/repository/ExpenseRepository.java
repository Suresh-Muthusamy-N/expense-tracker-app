package my.projects.expense.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import my.projects.expense.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long>{

}
