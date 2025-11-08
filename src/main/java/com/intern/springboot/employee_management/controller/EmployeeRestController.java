package com.intern.springboot.employee_management.controller;

import com.intern.springboot.employee_management.model.Employee;
import com.intern.springboot.employee_management.service.EmployeeService;
import com.intern.springboot.employee_management.utils.ValidationUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/v1/employees")
public class EmployeeRestController {
    private static final Logger logger = LogManager.getLogger(EmployeeService.class);
    @Autowired
    private EmployeeService employeeService;
    // GET /api/employees?name=...&page=0&size=10&sort=name,asc

    @GetMapping
    public ResponseEntity<Page<Employee>> listEmployees(
            @RequestParam(name = "name", required = false) String name,
            @PageableDefault(size = 10) Pageable pageable
    ) {
        Page<Employee> result = employeeService.listAllEmployees(name, pageable);
        return ResponseEntity.ok(result);
    }
    // GET /api/employees/{id}

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") Long id) {
        Employee emp = employeeService.getEmployeeById(id);
        if (emp == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(emp);
    }
    // POST /api/v1/employees

    @PostMapping
    public ResponseEntity<Employee> create(@RequestBody Employee employee) {
        Employee created = employeeService.addEmployee(employee);
        var location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        try {
            // Check if employee exists
            Employee existingEmployee = employeeService.getEmployeeById(id);
            if (existingEmployee == null) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("message", "Employee not found");
                errorResponse.put("errors", List.of("Employee not found with id: " + id));
                return ResponseEntity.notFound().build();
            }

            // Validate input
            List<String> validationErrors = ValidationUtils.validateEmployee(employee);
            if (!validationErrors.isEmpty()) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("message", "Validation failed");
                errorResponse.put("errors", validationErrors);
                return ResponseEntity.badRequest().body(errorResponse);
            }

            // Set ID to ensure we're updating the correct employee
            employee.setId(id);

            // Check email uniqueness (excluding current employee)
            if (!existingEmployee.getEmail().equalsIgnoreCase(employee.getEmail()) &&
                    employeeService.isEmailExists(employee.getEmail())) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("message", "Email already exists");
                errorResponse.put("errors", List.of("Email already exists"));
                return ResponseEntity.badRequest().body(errorResponse);
            }

            // Update employee
            employeeService.updateEmployee(employee);

            // Return updated employee
            Employee updatedEmployee = employeeService.getEmployeeById(id);
            return ResponseEntity.ok(updatedEmployee);

        } catch (Exception e) {
            logger.error("Error updating employee with id: {}", id, e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("message", "An error occurred: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteEmployee(@PathVariable Long id) {
        try {
            // Check if employee exists
            Employee existingEmployee = employeeService.getEmployeeById(id);
            if (existingEmployee == null) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("message", "Employee not found");
                errorResponse.put("errors", List.of("Employee not found with id: " + id));
                return ResponseEntity.notFound().build();
            }

            // Delete employee
            employeeService.deleteEmployee(id);

            // Return success response
            Map<String, Object> successResponse = new HashMap<>();
            successResponse.put("message", "Employee deleted successfully");
            successResponse.put("deletedEmployeeId", id);
            return ResponseEntity.ok(successResponse);

        } catch (Exception e) {
            logger.error("Error deleting employee with id: {}", id, e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("message", "An error occurred: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

}
