package com.proyect.dashboard.repository;

import com.proyect.dashboard.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    // Aquí ya tienes heredados métodos como save(), findAll(), findById(), deleteById()

    List<Cliente> findByEstadoRegistro(String estado);
}