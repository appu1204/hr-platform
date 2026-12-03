package com.hr.employee_service.dto.response;

import java.time.LocalDateTime;

public record DepartmentResponse(
    Long deptId,
    String deptCode,
    String deptName,
    Long managerId,
    boolean active,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
