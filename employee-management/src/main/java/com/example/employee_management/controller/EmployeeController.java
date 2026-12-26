
package com.example.employee_management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.employee_management.entity.Employee;
import com.example.employee_management.service.EmployeeService;
import com.example.employee_management.dto.EmployeeDTO;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	private final EmployeeService employeeService;

	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	@GetMapping
	public ResponseEntity<List<EmployeeDTO>> getAllEmployees() {

		List<EmployeeDTO> employees = employeeService.getAllEmployeeDTOs();

		return new ResponseEntity<>(employees, HttpStatus.OK);
	}

//	@PostMapping
//	public ResponseEntity<Employee> createEmployee(@Valid @RequestBody Employee employee) {
//
//		Employee savedEmployee = employeeService.saveEmployee(employee);
//
//		return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
//	}
	@PostMapping
	public ResponseEntity<EmployeeDTO> createEmployee(@Valid @RequestBody EmployeeDTO dto) {

		EmployeeDTO savedEmployee = employeeService.saveEmployeeDTO(dto);

		return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
	}

//	@GetMapping("/{id}")
//	public Employee getEmployeeById(@PathVariable Long id) {
//		return employeeService.getEmployeeById(id);
//	}
	@GetMapping("/{id}")
	public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable Long id) {

		EmployeeDTO employee = employeeService.getEmployeeDTOById(id);

		return new ResponseEntity<>(employee, HttpStatus.OK);
	}

//	@PutMapping("/{id}")
//	public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @Valid @RequestBody Employee employee) {
//
//		Employee updatedEmployee = employeeService.updateEmployee(id, employee);
//
//		return new ResponseEntity<>(updatedEmployee, HttpStatus.OK);
//	}
	@PutMapping("/{id}")
	public ResponseEntity<EmployeeDTO> updateEmployee(@PathVariable Long id, @Valid @RequestBody EmployeeDTO dto) {

		EmployeeDTO updatedEmployee = employeeService.updateEmployeeDTO(id, dto);

		return new ResponseEntity<>(updatedEmployee, HttpStatus.OK);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {

		employeeService.deleteEmployee(id);

		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	@GetMapping("/page")
	public ResponseEntity<Page<EmployeeDTO>> getEmployeesWithPagination(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "id") String sortBy) {

		Page<EmployeeDTO> employees = employeeService.getEmployeesWithPagination(page, size, sortBy);

		return new ResponseEntity<>(employees, HttpStatus.OK);
	}

	@GetMapping("/search/name")
	public ResponseEntity<List<EmployeeDTO>> searchByName(@RequestParam String name) {

		return ResponseEntity.ok(employeeService.searchByName(name));
	}

	@GetMapping("/search/department")
	public ResponseEntity<List<EmployeeDTO>> searchByDepartment(@RequestParam String department) {

		return ResponseEntity.ok(employeeService.searchByDepartment(department));
	}

}
