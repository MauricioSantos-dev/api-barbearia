package com.fade.apibarbearia.repository;

import com.fade.apibarbearia.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
