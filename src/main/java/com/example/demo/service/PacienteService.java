package com.example.demo.service;

import com.example.demo.entity.Paciente;
import java.util.List;

public interface PacienteService {
    Paciente create(Paciente paciente);
    Paciente update(Paciente paciente);
    void delete(String dni);
    Paciente read(String dni);
    List<Paciente> readAll();
}
