package com.example.demo.dao;

import com.example.demo.entity.HistoriaClinica;
import java.util.List;
import java.util.Optional;

public interface HistoriaClinicaDao {
    HistoriaClinica save(HistoriaClinica historiaClinica);
    Optional<HistoriaClinica> findById(Long id);
    List<HistoriaClinica> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
