package com.te.ems.service;

import java.util.Optional;

import com.te.ems.dto.StudentDto;

public interface StudentService {

		Optional<String> registerStudent(StudentDto studentDto);

}
