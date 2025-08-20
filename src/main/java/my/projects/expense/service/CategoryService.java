package my.projects.expense.service;

import java.util.List;

import my.projects.expense.dto.CategoryDto;

public interface CategoryService {
	
	CategoryDto createCategory(CategoryDto categoryDto);
	
	CategoryDto getCategoryById(Long id);
	
	List<CategoryDto> getAllCategories();
	
	CategoryDto updateCategory(Long id, CategoryDto categoryDto);
	
	void deleteCategory(Long id);
	
	

}
