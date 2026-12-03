package com.hr.employee_service.dto.response;

import java.util.List;

import org.springframework.data.domain.Page;

/** This is Page format to return the data from the database in chunks
 * <T> -> i have used generic so that Response DTO Change and but format will remain same
 * example -> DepartmentResponse, EmployeeResponse...
 * List<T> -> content in that page
 * page -> page number
 * toatlElements -> total data in the database
 * last -> true / false is this is last page or not
 */
public record PageResponse<T>(
    List<T> content,
    int page,
    int size,
    long totalElements,
    boolean last
) {

    public static <T> PageResponse<T> from(Page<T> page) {

        return new PageResponse<>(
            page.getContent(),
            page.getNumber(),
            page.getSize(),
            page.getTotalElements(),
            page.isLast()
        );
    }
}