package com.example.demo.dao.impl;

import com.example.demo.dao.PacienteDao;
import com.example.demo.entity.Paciente;
import com.example.demo.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PacienteDaoImpl implements PacienteDao {
    private final PacienteRepository pacienteRepository;

    @Override
    public Paciente save(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    @Override
    public Optional<Paciente> findById(String dni) {
        return pacienteRepository.findById(dni);
    }

    @Override
    public List<Paciente> findAll() {
        return pacienteRepository.findAll();
    }

    @Override
    public void deleteById(String dni) {
        pacienteRepository.deleteById(dni);
    }

    @Override
    public boolean existsById(String dni) {
        return pacienteRepository.existsById(dni);
    }

    @Override
    public long count() {
        return pacienteRepository.count();
    }
}
