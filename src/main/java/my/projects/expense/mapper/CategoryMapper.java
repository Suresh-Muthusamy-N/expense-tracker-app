package my.projects.expense.mapper;

import my.projects.expense.dto.CategoryDto;
import my.projects.expense.entity.Category;

public class CategoryMapper {

	//Map CategoryDto to Category entity
	public static Category mapToCategory(CategoryDto categoryDto) {
		
		Category category = new Category();

		category.setId(categoryDto.getId());
		category.setName(categoryDto.getName());
		return category;
		
	}
	
	//Map Category entity to CategoryDto 
	public static CategoryDto mapToCategoryDto(Category category) {
		CategoryDto categoryDto = new CategoryDto();
		
		categoryDto.setId(category.getId());
		categoryDto.setName(category.getName());
		
		return categoryDto;		
	}
	
}
