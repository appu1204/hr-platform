package com.hr.employee_service.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreateDepartmentRequest(

    @NotBlank (message = "Department code is required")
    @Size (min = 2, max = 20, message = "Department code must be between 2 and 20 characters")
    @Pattern (regexp = "^[A-Za-z0-9_-]+$")
    String deptCode,

    @NotBlank (message = "Department name is required")
    @Size (min = 2, max = 100, message = "Department name must be between 2 and 100 characters")
    String deptName,

    @Positive (message = "Manager Id must be Positive")
    Long managerId
) {
    public CreateDepartmentRequest {
        deptCode = (deptCode != null) ? deptCode.trim() : null;
        deptName = (deptName != null) ? deptName.trim() : null;
    }
}
