package com.proyect.dashboard.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity // Indica que esta clase es una tabla de base de datos
@Table(name = "clientes") // Nombre de la tabla
@Data   // Genera automáticamente Getters, Setters, toString, etc. (Lombok)
public class Cliente {

    @Id // Define la llave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Autoincremental
    private Long id;

    @Column(nullable = false)
    private String nombre;

    private String direccion;

    private String telefono;

    private LocalDateTime fechaRegistro;

    private String estadoRegistro;

    // Se ejecuta automáticamente antes de guardar el cliente
    @PrePersist
    protected void onCreate() {
        fechaRegistro = LocalDateTime.now();
    }
}