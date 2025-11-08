package com.intern.springboot.employee_management.utils.Mapper;

import org.springframework.stereotype.Component;

import com.intern.springboot.employee_management.entity.EmployeeEntity;
import com.intern.springboot.employee_management.model.Employee;


@Component
public class EmployeeMapper {
    
    public Employee entityToModel(EmployeeEntity entity) {
        if (entity == null) {
            return null;
        }
        
        Employee model = new Employee();
        model.setId(entity.getId());
        model.setName(entity.getName());
        model.setEmail(entity.getEmail());
        model.setPhoneNumber(entity.getPhoneNumber());
        model.setDob(entity.getDob());
        
        return model;
    }
    public EmployeeEntity modelToEntity(Employee model) {
        if (model == null) {
            return null;
        }
        
        EmployeeEntity entity = new EmployeeEntity();
        entity.setName(model.getName());
        entity.setEmail(model.getEmail());
        entity.setPhoneNumber(model.getPhoneNumber());
        entity.setDob(model.getDob());
        
        return entity;
    }
  
    public EmployeeEntity updateEntityFromModel(EmployeeEntity existingEntity, Employee model) {
        if (existingEntity == null || model == null) {
            return existingEntity;
        }
        existingEntity.setName(model.getName());
        existingEntity.setEmail(model.getEmail());
        existingEntity.setPhoneNumber(model.getPhoneNumber());
        existingEntity.setDob(model.getDob());
        
        return existingEntity;
    }
}
