package my.projects.expense.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import my.projects.expense.dto.CategoryDto;
import my.projects.expense.service.CategoryService;

@Tag(
		name = "CRUD REST APIs for category resource",
		description = "CRUD REST APIs for category resource - Create Category" +
						"Update Category, Get Category and Delete Category"
		)
		
@RestController
@RequestMapping("/api/categories")
public class CategoryController {

	private CategoryService categoryService;

	//Consructor Injection
	public CategoryController(CategoryService categoryService) {
		super();
		this.categoryService = categoryService;
	}
	
	//Build create category REST api
	@Operation(
			summary = "Create Category REST API",
			description = "Create Category REST API to save category into database"
			)
	@ApiResponse(
			responseCode = "201",
			description = "HTTP STATUS 201 Created"
			)
	@PostMapping
	public ResponseEntity<CategoryDto> createCategory(@RequestBody CategoryDto categoryDto){
		
		CategoryDto response = categoryService.createCategory(categoryDto);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	//Build get category by Id REST api
	@Operation(
			summary = "Get Category REST API",
			description = "Get Category REST API to get category from database"
			)
	@ApiResponse(
			responseCode = "200",
			description = "HTTP STATUS 200 Ok"
			)
	@GetMapping("/{id}")
	public ResponseEntity<CategoryDto> getCategoryById(@PathVariable("id") Long categoryId){
		CategoryDto response = categoryService.getCategoryById(categoryId);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	//Build get all category REST api
	@Operation(
			summary = "Get all Categories REST API",
			description = "Get all Categories REST API to get category from database"
			)
	@ApiResponse(
			responseCode = "200",
			description = "HTTP STATUS 200 Ok"
			)
	@GetMapping
	public ResponseEntity<List<CategoryDto>> getAllCategories(){
		List<CategoryDto> responseList = categoryService.getAllCategories();
		return new ResponseEntity<>(responseList, HttpStatus.OK);
	}
	
	//Build update category REST api
	@Operation(
			summary = "Update Category REST API",
			description = "Update Category REST API to get category in a database"
			)
	@ApiResponse(
			responseCode = "200",
			description = "HTTP STATUS 200 Ok"
			)
	@PutMapping("/{id}/update")
	public ResponseEntity<CategoryDto> updateCategory(@PathVariable("id") Long categoryId, @RequestBody CategoryDto categoryDto){
		CategoryDto responseDto = categoryService.updateCategory(categoryId, categoryDto);
		return new ResponseEntity<>(responseDto, HttpStatus.OK);
	}
	
	//Build delete category REST api
	@Operation(
			summary = "Delete Category REST API",
			description = "Delete Category REST API to get category in a database"
			)
	@ApiResponse(
			responseCode = "200",
			description = "HTTP STATUS 200 Ok"
			)
	@DeleteMapping("/{id}/delete")
	public ResponseEntity<String> deleteCategory(@PathVariable("id") Long categoryId){
		categoryService.deleteCategory(categoryId);
		return new ResponseEntity<>("Category Deleted Successfully", HttpStatus.OK);
	}
	
}
