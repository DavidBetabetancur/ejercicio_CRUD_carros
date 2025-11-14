package com.carros.carrosaut.repository;

import com.carros.carrosaut.models.Automovil;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutomovilRepository extends JpaRepository<Automovil,Long> {
}
