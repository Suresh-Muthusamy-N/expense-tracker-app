package my.projects.expense.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
		description = " Category Dto (Data Transfer Object) to transfer the data between client and server"
		)
public class CategoryDto {
	
	private Long id;
	@Schema(
			description = "Category name"
			)
	private String name;
	
	//All args constructor
	public CategoryDto(Long id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	//No args constructor
	public CategoryDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	//Getters and setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	

}
