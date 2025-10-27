package com.emp.service;

import com.emp.dto.APIResponseDto;
import com.emp.dto.EmployeeDto;

public interface EmployeeService {
    EmployeeDto saveEmployee(EmployeeDto employeeDto);
   // EmployeeDto getEmployeeById(Long employeeId);
    APIResponseDto getEmployeeById(Long employeeId);

}