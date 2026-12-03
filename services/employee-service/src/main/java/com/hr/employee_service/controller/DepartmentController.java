package com.hr.employee_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hr.employee_service.dto.request.CreateDepartmentRequest;
import com.hr.employee_service.dto.response.DepartmentResponse;
import com.hr.employee_service.dto.response.PageResponse;
import com.hr.employee_service.service.DepartmentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping ("/v1/departments")
@RequiredArgsConstructor 
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<DepartmentResponse> createDepartment(
        @Valid 
        @RequestBody CreateDepartmentRequest request) {
        
        DepartmentResponse response = departmentService.createDepartment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<PageResponse<DepartmentResponse>> getAllDepartment(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {
        PageResponse<DepartmentResponse> response = departmentService.getAllDepartment(page, size);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
