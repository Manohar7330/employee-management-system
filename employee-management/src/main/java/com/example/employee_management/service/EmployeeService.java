
package com.example.employee_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.employee_management.entity.Employee;
import com.example.employee_management.repository.EmployeeRepository;
import com.example.employee_management.exception.ResourceNotFoundException;
import com.example.employee_management.mapper.EmployeeMapper;
import com.example.employee_management.dto.EmployeeDTO;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service
public class EmployeeService {

	private final EmployeeRepository employeeRepository;

	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}

	public Employee saveEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}

//	public Employee getEmployeeById(Long id) {
//		return employeeRepository.findById(id)
//				.orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));
//	}

	public Employee getEmployeeById(Long id) {

		return employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + id));
	}

	public Employee updateEmployee(Long id, Employee updatedEmployee) {

		Employee existingEmployee = employeeRepository.findById(id)
//				.orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));
//		Employee existingEmployee = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + id));

		existingEmployee.setName(updatedEmployee.getName());
		existingEmployee.setEmail(updatedEmployee.getEmail());
		existingEmployee.setDepartment(updatedEmployee.getDepartment());
		existingEmployee.setSalary(updatedEmployee.getSalary());

		return employeeRepository.save(existingEmployee);
	}

	public void deleteEmployee(Long id) {

//		Employee employee = employeeRepository.findById(id)
//				.orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + id));

		employeeRepository.delete(employee);
	}

	public EmployeeDTO getEmployeeDTOById(Long id) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + id));

		EmployeeDTO employeeDTO = new EmployeeDTO(employee.getId(), employee.getName(), employee.getEmail(),
				employee.getDepartment(), employee.getSalary());

		return employeeDTO;
	}

	public List<EmployeeDTO> getAllEmployeeDTOs() {

		List<Employee> employees = employeeRepository.findAll();

		List<EmployeeDTO> employeeDTOs = new ArrayList<>();

		for (Employee employee : employees) {

			EmployeeDTO dto = new EmployeeDTO(employee.getId(), employee.getName(), employee.getEmail(),
					employee.getDepartment(), employee.getSalary());

			employeeDTOs.add(dto);
		}

		return employeeDTOs;
	}

	public EmployeeDTO saveEmployeeDTO(EmployeeDTO dto) {

		Employee employee = new Employee();

		employee.setName(dto.getName());
		employee.setEmail(dto.getEmail());
		employee.setDepartment(dto.getDepartment());
		employee.setSalary(dto.getSalary());

		Employee savedEmployee = employeeRepository.save(employee);

		EmployeeDTO response = new EmployeeDTO(savedEmployee.getId(), savedEmployee.getName(), savedEmployee.getEmail(),
				savedEmployee.getDepartment(), savedEmployee.getSalary());

		return response;
	}

	public EmployeeDTO updateEmployeeDTO(Long id, EmployeeDTO dto) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + id));

		employee.setName(dto.getName());
		employee.setEmail(dto.getEmail());
		employee.setDepartment(dto.getDepartment());
		employee.setSalary(dto.getSalary());

		Employee updatedEmployee = employeeRepository.save(employee);

		EmployeeDTO response = new EmployeeDTO(updatedEmployee.getId(), updatedEmployee.getName(),
				updatedEmployee.getEmail(), updatedEmployee.getDepartment(), updatedEmployee.getSalary());

		return response;
	}
	public Page<EmployeeDTO> getEmployeesWithPagination(
	        int page, int size, String sortBy) {

	    Pageable pageable = PageRequest.of(
	            page,
	            size,
	            Sort.by(sortBy).ascending()
	    );

	    Page<Employee> employees = employeeRepository.findAll(pageable);

	    return employees.map(EmployeeMapper::toDTO);
	}
	public List<EmployeeDTO> searchByName(String name) {

	    List<Employee> employees =
	            employeeRepository.findByNameContainingIgnoreCase(name);

	    List<EmployeeDTO> result = new ArrayList<>();

	    for (Employee employee : employees) {
	        result.add(EmployeeMapper.toDTO(employee));
	    }

	    return result;
	}

	public List<EmployeeDTO> searchByDepartment(String department) {

	    List<Employee> employees =
	            employeeRepository.findByDepartmentIgnoreCase(department);

	    List<EmployeeDTO> result = new ArrayList<>();

	    for (Employee employee : employees) {
	        result.add(EmployeeMapper.toDTO(employee));
	    }

	    return result;
	}

}
