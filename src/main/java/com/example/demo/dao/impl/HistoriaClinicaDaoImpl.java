package com.example.demo.dao.impl;

import com.example.demo.dao.HistoriaClinicaDao;
import com.example.demo.entity.HistoriaClinica;
import com.example.demo.repository.HistoriaClinicaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class HistoriaClinicaDaoImpl implements HistoriaClinicaDao {
    private final HistoriaClinicaRepository historiaClinicaRepository;

    @Override
    public HistoriaClinica save(HistoriaClinica historiaClinica) {
        return historiaClinicaRepository.save(historiaClinica);
    }

    @Override
    public Optional<HistoriaClinica> findById(Long id) {
        return historiaClinicaRepository.findById(id);
    }

    @Override
    public List<HistoriaClinica> findAll() {
        return historiaClinicaRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        historiaClinicaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return historiaClinicaRepository.existsById(id);
    }

    @Override
    public long count() {
        return historiaClinicaRepository.count();
    }
}
