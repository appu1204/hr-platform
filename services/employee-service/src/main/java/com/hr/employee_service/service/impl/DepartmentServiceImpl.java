package com.hr.employee_service.service.impl;

import com.hr.employee_service.repository.DepartmentRepository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.hr.employee_service.dto.request.CreateDepartmentRequest;
import com.hr.employee_service.dto.response.DepartmentResponse;
import com.hr.employee_service.dto.response.PageResponse;
import com.hr.employee_service.entity.Department;
import com.hr.employee_service.mapper.DepartmentMapper;
import com.hr.employee_service.service.DepartmentService;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class DepartmentServiceImpl implements DepartmentService{
    
    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Override 
    @Transactional 
    public DepartmentResponse createDepartment(CreateDepartmentRequest request) {
        String deptCode = request.deptCode().trim().toUpperCase();

        if (departmentRepository.existsByDeptCode(deptCode)) {
            throw new RuntimeException("Department code " + deptCode + " already exists");
        }

        if (departmentRepository.existsByDeptName(request.deptName())) {
            throw new RuntimeException("Department code " + request.deptName() + " already exists");
        }

        Department department = departmentMapper.toEntity(request, deptCode);
        Department saved = departmentRepository.save(department);

        return departmentMapper.tResponse(saved);

    }

    @Override 
    @Transactional (readOnly = true)
    public PageResponse<DepartmentResponse> getAllDepartment(int page, int size) {
        int validatedPage = Math.max(page, 0);
        int validatedSize = Math.min(Math.max(size, 1), 100);

        Pageable pageable = PageRequest.of(
            validatedPage,
            validatedSize,
            Sort.by("deptId").ascending()
        );

        Page<DepartmentResponse> mappedPage = departmentRepository
                .findAll(pageable)
                .map(departmentMapper::tResponse);

        return PageResponse.from(mappedPage);
    }
}
