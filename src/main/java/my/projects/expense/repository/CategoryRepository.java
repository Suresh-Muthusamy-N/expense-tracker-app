package my.projects.expense.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import my.projects.expense.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long>{

}
