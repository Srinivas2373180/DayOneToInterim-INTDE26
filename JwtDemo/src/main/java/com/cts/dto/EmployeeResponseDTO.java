package com.cts.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmployeeResponseDTO {

    private Long employeeId;
    private String employeeName;
    private String department;
    private Double salary;
}

