package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "historia_clinica")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistoriaClinica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "hist_id")
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pac_dni", referencedColumnName = "pac_dni", nullable = false)
    private Paciente paciente;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "med_cmp", referencedColumnName = "med_cmp", nullable = false)
    private Medico medico;

    @Column(name = "hist_fecha_atencion", nullable = false)
    @NotNull(message = "La fecha de atención es obligatoria")
    private LocalDate fechaAtencion;

    @Column(name = "hist_diagnostico", length = 500)
    @Size(max = 500, message = "El diagnóstico no puede exceder 500 caracteres")
    private String diagnostico;

    @Column(name = "hist_analisis", length = 500)
    @Size(max = 500, message = "El análisis no puede exceder 500 caracteres")
    private String analisis;

    @Column(name = "hist_tratamiento", length = 500)
    @Size(max = 500, message = "El tratamiento no puede exceder 500 caracteres")
    private String tratamiento;
}