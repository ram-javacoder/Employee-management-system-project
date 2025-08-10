package com.te.ems.service;

import java.util.Optional;

import com.te.ems.dto.EmployeeDto;

public interface EmployeeService {

	Optional<String> registerEmployee(EmployeeDto employeeDto);
	
}
