package com.tns.mallservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tns.mallservice.entity.Mall;

public interface MallRepository extends JpaRepository<Mall, Long> {
}