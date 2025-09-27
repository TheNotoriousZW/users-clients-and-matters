package com.users.userservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.users.userservice.entities.UserDetail;

public interface UserRepo extends JpaRepository<UserDetail, Long>{
    
    UserDetail findByEmailIgnoreCase(String email);
    boolean existsByEmail(String email);
}
