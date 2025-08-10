package com.te.ems.controller;

import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.te.ems.dto.EmployeeDto;
import com.te.ems.dto.LoginDto;
import com.te.ems.dto.StudentDto;
import com.te.ems.response.ApiResponse;
import com.te.ems.service.EmployeeService;
import com.te.ems.service.StudentService;
import com.te.ems.service.TrainerService;
import com.te.ems.utils.jwt.JwtUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@RequestMapping(path = "/public")
@RestController
public class ApplicationController {

	private final JwtUtils jwtUtils;
	private final AuthenticationManager authenticationManager;
	private final EmployeeService employeeService;
	private final StudentService studentService;
	private final TrainerService trainerService;


	@PostMapping(path = "/student/register")
	public ApiResponse<String> registerStudent(@RequestBody StudentDto studentDto) {
		log.info("StudentController:registerStudent execution start, {}", studentDto);
		Optional<String> stuId = studentService.registerStudent(studentDto);
		if (stuId.isPresent()) {
			return new ApiResponse<String>("Student registration successfull!", null, stuId.get());
		}
		throw new RuntimeException("Student registration failed");
	}

	@PostMapping(path = "/employee/register")
	public ApiResponse<String> registerEmployee(@RequestBody EmployeeDto employeeDto) {
		log.info("EmployeeController:registerEmployee execution start, {}", employeeDto);
		Optional<String> empId = employeeService.registerEmployee(employeeDto);
		if (empId.isPresent()) {
			return new ApiResponse<String>("Employee registration successfull!", null, empId.get());
		}
		throw new RuntimeException("Employee registration failed");
	}
	@PostMapping(path = "/login")
	public ApiResponse<Object> login(@RequestBody LoginDto loginDto) {
		authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword()));
		String token = jwtUtils.generateToken(loginDto.getUsername());
		return new ApiResponse<Object>("Login successfull!", token, null);
	}
}
