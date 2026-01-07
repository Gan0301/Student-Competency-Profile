package com.example.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.sys_user;

public interface sys_uesrRepository extends JpaRepository<sys_user, Long> {
    
    Optional<sys_user>findByUsername(String username);
}
