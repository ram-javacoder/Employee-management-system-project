package com.te.ems.service.impl;

import com.te.ems.dto.EmployeeDto;
import com.te.ems.entity.Employee;
import com.te.ems.entity.Roles;
import com.te.ems.repository.AppUserRepository;
import com.te.ems.repository.EmployeeRepository;
import com.te.ems.repository.RoleRepository;
import com.te.ems.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@RequiredArgsConstructor
@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final RoleRepository roleRepository;
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Optional<String> registerEmployee(EmployeeDto employeeDto) {
        log.info("EmployeeServiceImpl:registerEmployee execution start, {}", employeeDto);
        Employee employee = new Employee();
        BeanUtils.copyProperties(employeeDto, employee);
        log.debug("EmployeeServiceImpl:registerEmployee, employee entity object created {}", employee);
        Optional<Roles> employeeRole = roleRepository.findByRoleName("ROLE_EMPLOYEE");
        if (employeeRole.isPresent()) {



		}
        return null;
    }
}
