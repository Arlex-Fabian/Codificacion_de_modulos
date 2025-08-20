package com.example.prueba_sena.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "libreta")

public class Libreta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String domicilio;
    private String telefono;


}

