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
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class EmployeeController {
    private static final Logger logger = LogManager.getLogger(EmployeeController.class);
    @Autowired
    private EmployeeService employeeService;

    @RequestMapping("list-employee")
    public String listAllEmployees(ModelMap model,
                                   @RequestParam(name = "name", required = false) String name,
                                   @PageableDefault(size = 10) Pageable pageable) {
        Page<Employee> employees = employeeService.listAllEmployees(name, pageable);
        model.addAttribute("employees", employees);
        model.addAttribute("name", name);
        return "listEmployee";
    }

    @RequestMapping("add-employee")
    public String showAddEmployeeForm(ModelMap model) {
        Employee employee = new Employee();
        logger.info("Controller - Created new Employee: {}", employee);
        model.addAttribute("employee", employee);
        return "addEmployee";
    }

    @RequestMapping("update-employee")
    public String showUpdateEmployeeForm(@RequestParam("id") Long id, ModelMap model) {
        try {
            Employee exist = employeeService.getEmployeeById(id);
            if (exist == null) {
                model.addAttribute("validationErrors", List.of("Employee not found"));
                return "redirect:/list-employee";
            }
            model.addAttribute("employee", exist);
            return "updateEmployee";
        } catch (Exception e) {
            logger.error("Error loading update form for employee id={}", id, e);
            model.addAttribute("validationErrors", List.of("An error occurred: " + e.getMessage()));
            return "redirect:/list-employee";
        }
    }

    @PostMapping("update-employee")
    public String updateEmployee(@ModelAttribute("employee") Employee employee, ModelMap model) {
        try {
            Employee exist = employeeService.getEmployeeById(employee.getId());
            if (exist == null) {
                model.addAttribute("validationErrors", List.of("Employee not found"));
                return "redirect:/list-employee";
            }

            List<String> validationErrors = ValidationUtils.validateEmployee(employee);
            if (!validationErrors.isEmpty()) {
                model.addAttribute("validationErrors", validationErrors);
                model.addAttribute("employee", employee);
                return "updateEmployee";
            }

            // Apply changes to the existing employee model
            exist.setName(employee.getName());
            exist.setEmail(employee.getEmail());
            exist.setPhoneNumber(employee.getPhoneNumber());
            if (employee.getDob() != null) {
                exist.setDob(employee.getDob());
            }


            employeeService.updateEmployee(exist);
            return "redirect:/list-employee";
        } catch (Exception e) {
            logger.error("Error updating employee id={}", employee.getId(), e);
            model.addAttribute("validationErrors", List.of("An error occurred: " + e.getMessage()));
            model.addAttribute("employee", employee);
            return "updateEmployee";

        }
    }

    @PostMapping("add-employee")
    public String addEmployee(@ModelAttribute("employee") Employee employee, ModelMap model) {
        try {
            logger.info("Controller - Employee Name: {}", employee.getName());
            logger.info("Controller - Employee Email: {}", employee.getEmail());


            List<String> validationErrors = ValidationUtils.validateEmployee(employee);
            if (!validationErrors.isEmpty()) {
                model.addAttribute("validationErrors", validationErrors);
                model.addAttribute("employee", employee);
                return "addEmployee";
            }

            if (employeeService.isEmailExists(employee.getEmail())) {
                model.addAttribute("validationErrors", List.of("Email already exists"));
                model.addAttribute("employee", employee);
                return "addEmployee";
            }

            employeeService.addEmployee(employee);
            return "redirect:/list-employee";

        } catch (Exception e) {
            logger.error("Error in addEmployee controller", e);
            model.addAttribute("validationErrors", List.of("An error occurred: " + e.getMessage()));
            model.addAttribute("validationErrors", List.of("An error occurred: " + e.getMessage()));
            model.addAttribute("employee", employee);
            return "addEmployee";
        }
    }

    @PostMapping("delete-employee")
    public String deleteEmployee(@RequestParam("id") Long id, ModelMap model) {
        try {
            employeeService.deleteEmployee(id);
            return "redirect:/list-employee";
        } catch (Exception e) {
            logger.error("Error deleting employee id={}", id, e);
            model.addAttribute("validationErrors", List.of("An error occurred: " + e.getMessage()));
            return "redirect:/list-employee";
        }
    }

}
