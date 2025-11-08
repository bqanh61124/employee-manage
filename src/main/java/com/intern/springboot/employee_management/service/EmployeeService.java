package com.intern.springboot.employee_management.service;

import com.intern.springboot.employee_management.entity.EmployeeEntity;
import com.intern.springboot.employee_management.model.Employee;
import com.intern.springboot.employee_management.repository.EmployeeRepository;
import com.intern.springboot.employee_management.utils.Mapper.EmployeeMapper;
import com.intern.springboot.employee_management.utils.ValidationUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
public class EmployeeService {
    private static final Logger logger = LogManager.getLogger(EmployeeService.class);

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private EmployeeMapper employeeMapper;


    public Page<Employee> listAllEmployees(String name, Pageable pageable) {
        Page<EmployeeEntity> entities = (name == null || name.isBlank())
                ? employeeRepository.findAll(pageable)
                : employeeRepository.findByNameContainingIgnoreCase(name, pageable);
        return entities.map(employeeMapper::entityToModel);
    }


    public Employee addEmployee(Employee employee) {
        List<String> validationErrors = ValidationUtils.validateEmployee(employee);
        if (!validationErrors.isEmpty()) {
            String errorMessage = "Validation failed: " + String.join(", ", validationErrors);
            throw new IllegalArgumentException(errorMessage);
        }

        try {
            logger.info("Service - Adding employee: {}", employee);

            EmployeeEntity entity = employeeMapper.modelToEntity(employee);
            logger.debug("Service - Entity before save: {}", entity);

            EmployeeEntity savedEntity = employeeRepository.save(entity);
            logger.debug("Service - Entity after save: {}", savedEntity);

            return employeeMapper.entityToModel(savedEntity);

        } catch (Exception e) {
            logger.error("Error in addEmployee service: ", e);
            throw e;
        }
    }


    public boolean isEmailExists(String email) {
        return employeeRepository.findByEmail(email).isPresent();
    }


    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .map(employeeMapper::entityToModel)
                .orElse(null);
    }

    @Transactional
    public void updateEmployee(Employee model) {
        if (model == null || model.getId() == null) {
            throw new IllegalArgumentException("Employee or id must not be null");
        }
        List<String> validationErrors = ValidationUtils.validateEmployee(model);
        if (!validationErrors.isEmpty()) {
            String errorMessage = "Validation failed: " + String.join(", ", validationErrors);
            throw new IllegalArgumentException(errorMessage);
        }
        EmployeeEntity exist = employeeRepository.findById(model.getId())
                .orElseThrow(() -> new IllegalArgumentException("Employee not found with id: " + model.getId()));
        if (model.getEmail() != null && !model.getEmail().equalsIgnoreCase(exist.getEmail())) {
            employeeRepository.findByEmail(model.getEmail()).ifPresent(conflict -> {
                if (!conflict.getId().equals(exist.getId())) {
                    throw new IllegalArgumentException("Email already exists");
                }
            });
        }
        employeeMapper.updateEntityFromModel(exist, model);
        employeeRepository.save(exist);
    }

    @Transactional
    public void deleteEmployee(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Employee ID must not be null");
        }

        EmployeeEntity employee = employeeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found with id: " + id));

        try {
            employeeRepository.delete(employee);
            logger.info("Service - Successfully deleted employee with ID: {}", id);
        } catch (Exception e) {
            logger.error("Error deleting employee with ID: {}", id, e);
            throw new RuntimeException("Failed to delete employee", e);
        }
    }
}
