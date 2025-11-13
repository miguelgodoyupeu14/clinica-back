package com.example.demo.service;

import com.example.demo.entity.HistoriaClinica;
import java.util.List;

public interface HistoriaClinicaService {
    HistoriaClinica create(HistoriaClinica historiaClinica);
    HistoriaClinica update(HistoriaClinica historiaClinica);
    void delete(Long id);
    HistoriaClinica read(Long id);
    List<HistoriaClinica> readAll();
}
