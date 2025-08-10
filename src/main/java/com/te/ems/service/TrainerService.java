package com.te.ems.service;

import java.util.Optional;

import com.te.ems.dto.TrainerDto;

public interface TrainerService {
	Optional<String> registerTrainer(TrainerDto trainerDto);
}
