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
import my.projects.expense.dto.ExpenseDto;
import my.projects.expense.service.ExpenseService;

@Tag(
		name ="CRUD REST APIs for Expense resource",
		description = "CRUD REST APIs for Expense resource - Create Expense" + 
						"Update Expense, Read Expense, Get Expense and Delete Expense"
		)
@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

	
	private ExpenseService expenseService;

	//Constructor injection
	public ExpenseController(ExpenseService expenseService) {
		super();
		this.expenseService = expenseService;
	}
	
	//Build create expense REST api
	@Operation(
			summary = "Create Expense REST API",
			description = "Create Expense REST API to save Expense in a database"
			)
	@ApiResponse(
				responseCode = "201",
				description = "HTTP Status 201 CREATED"
			)
	@PostMapping
	public ResponseEntity<ExpenseDto> createExpense(@RequestBody ExpenseDto expenseDto){
		ExpenseDto responseDto = expenseService.createExpense(expenseDto);
		return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
	}
	
	//Build get expense by id REST api
	@Operation(
			summary = "Get Expense REST API",
			description = "Get Expense REST API to get a  Expense from database"
			)
	@ApiResponse(
				responseCode = "200",
				description = "HTTP Status 200 OK"
			)
	@GetMapping("/{id}")
	public ResponseEntity<ExpenseDto> getExpenseById(@PathVariable Long id){
		ExpenseDto responseDto = expenseService.getExpenseById(id);
		return new ResponseEntity<>(responseDto, HttpStatus.OK);
	}
	
	//Build get all expenses REST api
	@Operation(
			summary = "Get all Expense REST API",
			description = "Get Expense REST API to get all  Expense from database"
			)
	@ApiResponse(
				responseCode = "200",
				description = "HTTP Status 200 OK"
			)
	@GetMapping
	public ResponseEntity<List<ExpenseDto>> getAllExpenses(){
		List<ExpenseDto> responseList = expenseService.getAllExpenses();
		return new ResponseEntity<>(responseList, HttpStatus.OK);
	}
	
	//Build update expense REST api
	@Operation(
			summary = "Update Expense REST API",
			description = "Update Expense REST API to Update an existing Expense in database"
			)
	@ApiResponse(
				responseCode = "200",
				description = "HTTP Status 200 OK"
			)
	@PutMapping("/{id}/update")
	public ResponseEntity<ExpenseDto> updateExpense(@PathVariable("id") Long expenseId, @RequestBody ExpenseDto expenseDto){
		ExpenseDto responseDto = expenseService.updateExpense(expenseId, expenseDto);
		return new ResponseEntity<>(responseDto, HttpStatus.OK);
	}
	
	
	//Build delete expense REST api
	@Operation(
			summary = "Delete Expense REST API",
			description = "Delete Expense REST API to Delete an existing Expense in database"
			)
	@ApiResponse(
				responseCode = "200",
				description = "HTTP Status 200 OK"
			)
	@DeleteMapping("/{id}/delete")
	public ResponseEntity<String> deleteExpenseById(@PathVariable("id") Long expenseId){
		expenseService.deleteExpenseById(expenseId);
		return new ResponseEntity<>("Expense deleted Succesfully", HttpStatus.OK);		
	}
	
}
