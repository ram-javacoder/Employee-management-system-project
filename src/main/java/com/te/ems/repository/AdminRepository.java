package com.te.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.te.ems.entity.Admin;

@Repository
public interface AdminRepository extends JpaRepository<Admin, String> {

}
