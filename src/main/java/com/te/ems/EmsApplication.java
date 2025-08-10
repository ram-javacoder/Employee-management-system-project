package com.te.ems;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.google.common.collect.Lists;
import com.te.ems.entity.Admin;
import com.te.ems.entity.AppUser;
import com.te.ems.entity.Roles;
import com.te.ems.repository.AdminRepository;
import com.te.ems.repository.AppUserRepository;
import com.te.ems.repository.RoleRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@SpringBootApplication
public class EmsApplication {

	private final AdminRepository adminRepository;
	private final RoleRepository roleRepository;
	private final AppUserRepository appUserRepository;
	private final PasswordEncoder passwordEncoder;

	public static void main(String[] args) {
		SpringApplication.run(EmsApplication.class, args);
	}

	@Bean
	public CommandLineRunner runner() {
		return args -> {
			Roles student = Roles.builder().roleName("ROLE_STUDENT").build();
			Roles employee = Roles.builder().roleName("ROLE_EMPLOYEE").build();
			Roles trainer = Roles.builder().roleName("ROLE_TRAINER").build();
			Roles admin = Roles.builder().roleName("ROLE_ADMIN").appUsers(Lists.newArrayList()).build();

			Admin admin01 = Admin.builder().adminId("ADMIN01").adminName("admin01").build();

			AppUser adminCredentials = AppUser.builder().username(admin01.getAdminId())
					.password(passwordEncoder.encode("qwerty")).roles(Lists.newArrayList()).build();

			roleRepository.save(student);
			roleRepository.save(employee);
			roleRepository.save(trainer);

			adminRepository.save(admin01);

			adminCredentials.getRoles().add(admin);
			admin.getAppUsers().add(adminCredentials);

			roleRepository.save(admin);
			appUserRepository.save(adminCredentials);
		};
	}

}
