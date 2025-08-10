package com.te.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.te.ems.entity.Trainer;

@Repository
public interface TrainerRepository extends JpaRepository<Trainer, String> {

}
