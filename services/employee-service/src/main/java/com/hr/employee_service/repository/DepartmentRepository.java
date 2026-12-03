package com.hr.employee_service.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.hr.employee_service.entity.Department;


public interface DepartmentRepository extends JpaRepository<Department, Long>{
    boolean existsByDeptCode(String deptCode);
    boolean existsByDeptName(String deptName);
    Page<Department> findAll(Pageable pageable);
}
