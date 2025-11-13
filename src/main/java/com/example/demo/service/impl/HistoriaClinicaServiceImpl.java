package com.example.demo.service.impl;

import com.example.demo.dao.HistoriaClinicaDao;
import com.example.demo.entity.HistoriaClinica;
import com.example.demo.service.HistoriaClinicaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class HistoriaClinicaServiceImpl implements HistoriaClinicaService {
    private final HistoriaClinicaDao historiaClinicaDao;

    @Override
    public HistoriaClinica create(HistoriaClinica historiaClinica) {
        return historiaClinicaDao.save(historiaClinica);
    }

    @Override
    public HistoriaClinica update(HistoriaClinica historiaClinica) {
        if (!historiaClinicaDao.existsById(historiaClinica.getId())) {
            throw new RuntimeException("Historia clínica no encontrada con ID: " + historiaClinica.getId());
        }
        return historiaClinicaDao.save(historiaClinica);
    }

    @Override
    public void delete(Long id) {
        if (!historiaClinicaDao.existsById(id)) {
            throw new RuntimeException("Historia clínica no encontrada con ID: " + id);
        }
        historiaClinicaDao.deleteById(id);
    }

    @Override
    public HistoriaClinica read(Long id) {
        return historiaClinicaDao.findById(id).orElse(null);
    }

    @Override
    public List<HistoriaClinica> readAll() {
        return historiaClinicaDao.findAll();
    }
}
