package com.hr.employee_service.service;

import com.hr.employee_service.dto.request.CreateDepartmentRequest;
import com.hr.employee_service.dto.response.DepartmentResponse;
import com.hr.employee_service.dto.response.PageResponse;

public interface DepartmentService {

    public DepartmentResponse createDepartment(CreateDepartmentRequest request);

    public PageResponse<DepartmentResponse> getAllDepartment(int page, int size);
}
