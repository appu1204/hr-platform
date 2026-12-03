package com.hr.employee_service.mapper;

import org.springframework.stereotype.Component;

import com.hr.employee_service.dto.request.CreateDepartmentRequest;
import com.hr.employee_service.dto.response.DepartmentResponse;
import com.hr.employee_service.entity.Department;

import lombok.Builder;

@Component 
@Builder 
public class DepartmentMapper {

    public Department toEntity(CreateDepartmentRequest request, String deptCode) {
        return Department.builder()
                .deptCode(deptCode)
                .deptName(request.deptName())
                .managerId(request.managerId())
                .build();
    }

    public DepartmentResponse tResponse(Department department) {
        return new DepartmentResponse(
                department.getDeptId(),
                department.getDeptCode(),
                department.getDeptName(),
                department.getManagerId(),
                department.isActive(),
                department.getCreatedAt(),
                department.getUpdatedAt()
        );
    }

}
