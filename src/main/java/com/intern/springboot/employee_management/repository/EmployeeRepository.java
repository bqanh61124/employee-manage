package com.intern.springboot.employee_management.repository;

import com.intern.springboot.employee_management.entity.EmployeeEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {
    Optional<EmployeeEntity> findByEmail(String email);

    Page<EmployeeEntity> findByNameContainingIgnoreCase(String name, Pageable pageable);
    // JpaRepository đã có sẵn: save(), findById(), findAll(), deleteById(), etc.
}
