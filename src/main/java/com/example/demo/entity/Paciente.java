package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "paciente")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Paciente {
    @Id
    @Column(name = "pac_dni", length = 15)
    @NotBlank(message = "El DNI es obligatorio")
    private String dni;

    @Column(name = "pac_nombre", length = 100, nullable = false)
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @Column(name = "pac_apellido_paterno", length = 100, nullable = false)
    @NotBlank(message = "El apellido paterno es obligatorio")
    private String apellidoPaterno;

    @Column(name = "pac_apellido_materno", length = 100, nullable = false)
    @NotBlank(message = "El apellido materno es obligatorio")
    private String apellidoMaterno;

    @Column(name = "pac_direccion", length = 200)
    private String direccion;

    @Column(name = "pac_telefono", length = 20)
    private String telefono;
}