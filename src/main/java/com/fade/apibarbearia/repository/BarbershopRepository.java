package com.fade.apibarbearia.repository;

import com.fade.apibarbearia.entities.Barbershop;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BarbershopRepository extends JpaRepository<Barbershop, Long> {
}
