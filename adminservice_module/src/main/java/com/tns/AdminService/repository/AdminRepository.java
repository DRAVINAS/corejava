package com.tns.AdminService.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tns.AdminService.Admin;
public interface AdminRepository extends JpaRepository<Admin, Integer> {
Admin findByUsernameAndPassword(String username,String password);
}