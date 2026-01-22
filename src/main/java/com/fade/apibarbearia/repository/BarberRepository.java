package com.fade.apibarbearia.repository;

import com.fade.apibarbearia.entities.Barber;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BarberRepository extends JpaRepository <Barber, Long> {
}
