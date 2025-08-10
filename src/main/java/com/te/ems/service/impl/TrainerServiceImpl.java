package com.te.ems.service.impl;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.te.ems.dto.TrainerDto;
import com.te.ems.repository.AppUserRepository;
import com.te.ems.repository.RoleRepository;
import com.te.ems.repository.TrainerRepository;
import com.te.ems.service.TrainerService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@Service
public class TrainerServiceImpl implements TrainerService {
	private final TrainerRepository trainerRepository;
	private final RoleRepository roleRepository;
	private final AppUserRepository appUserRepository;
	private final PasswordEncoder passwordEncoder;


	@Override
	public Optional<String> registerTrainer(TrainerDto trainerDto) {
		return Optional.empty();
	}
}

