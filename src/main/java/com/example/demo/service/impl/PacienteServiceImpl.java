package com.example.demo.service.impl;

import com.example.demo.dao.PacienteDao;
import com.example.demo.entity.Paciente;
import com.example.demo.service.PacienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PacienteServiceImpl implements PacienteService {
    private final PacienteDao pacienteDao;

    @Override
    public Paciente create(Paciente paciente) {
        return pacienteDao.save(paciente);
    }

    @Override
    public Paciente update(Paciente paciente) {
        if (!pacienteDao.existsById(paciente.getDni())) {
            throw new RuntimeException("Paciente no encontrado con DNI: " + paciente.getDni());
        }
        return pacienteDao.save(paciente);
    }

    @Override
    public void delete(String dni) {
        if (!pacienteDao.existsById(dni)) {
            throw new RuntimeException("Paciente no encontrado con DNI: " + dni);
        }
        pacienteDao.deleteById(dni);
    }

    @Override
    public Paciente read(String dni) {
        return pacienteDao.findById(dni).orElse(null);
    }

    @Override
    public List<Paciente> readAll() {
        return pacienteDao.findAll();
    }
}
