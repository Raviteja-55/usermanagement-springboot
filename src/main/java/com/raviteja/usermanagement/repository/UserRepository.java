package com.raviteja.usermanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.raviteja.usermanagement.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}