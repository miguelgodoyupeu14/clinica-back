package com.example.demo.dao;

import com.example.demo.entity.Paciente;
import java.util.List;
import java.util.Optional;

public interface PacienteDao {
    Paciente save(Paciente paciente);
    Optional<Paciente> findById(String dni);
    List<Paciente> findAll();
    void deleteById(String dni);
    boolean existsById(String dni);
    long count();
}
