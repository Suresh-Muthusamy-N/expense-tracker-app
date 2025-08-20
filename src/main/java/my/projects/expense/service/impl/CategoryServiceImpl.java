package my.projects.expense.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import my.projects.expense.dto.CategoryDto;
import my.projects.expense.entity.Category;
import my.projects.expense.exception.CategoryNotFoundException;
import my.projects.expense.mapper.CategoryMapper;
import my.projects.expense.repository.CategoryRepository;
import my.projects.expense.service.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService{

	private CategoryRepository categoryRepository;

	//Constructor injection
	public CategoryServiceImpl(CategoryRepository categoryRepository) {
		super();
		this.categoryRepository = categoryRepository;
	}

	@Override
	public CategoryDto createCategory(CategoryDto categoryDto) {
		Category category = CategoryMapper.mapToCategory(categoryDto);
		Category savedCategory = categoryRepository.save(category);
		CategoryDto responseDto = CategoryMapper.mapToCategoryDto(savedCategory);		
		return responseDto;
	}

	@Override
	public CategoryDto getCategoryById(Long id) {
		Category category =  categoryRepository.findById(id)
											   .orElseThrow(() -> new CategoryNotFoundException("Category Not Found with the Id : " + id));
		CategoryDto responseDto =  CategoryMapper.mapToCategoryDto(category);
		return responseDto;
	}

	@Override
	public List<CategoryDto> getAllCategories() {
		List<Category> listCategory =  categoryRepository.findAll();
		
		List<CategoryDto> responseList = listCategory.stream()
													 .map((category) -> CategoryMapper.mapToCategoryDto(category))
													 .collect(Collectors.toList());
		
		return responseList;
	}

	@Override
	public CategoryDto updateCategory(Long id, CategoryDto categoryDto) {
		Category category = categoryRepository.findById(id)
											  .orElseThrow(() -> new CategoryNotFoundException("Category Not Found with the Id : " + id));
		category.setName(categoryDto.getName());
		
//		Category updatedCategory = CategoryMapper.mapToCategory(categoryDto);
		Category savedCategory =  categoryRepository.save(category);
		CategoryDto responseDto =  CategoryMapper.mapToCategoryDto(savedCategory);
		
		return responseDto;
	}

	@Override
	public void deleteCategory(Long id) {
		
		Category category =  categoryRepository.findById(id)
											   .orElseThrow(() -> new CategoryNotFoundException("Category Not Found with the Id : " + id));
		categoryRepository.delete(category);
	}
	
	

}
