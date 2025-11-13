package com.example.demo.dao;

import com.example.demo.entity.Medico;
import java.util.List;
import java.util.Optional;

public interface MedicoDao {
    Medico save(Medico medico);
    Optional<Medico> findById(String cmp);
    List<Medico> findAll();
    void deleteById(String cmp);
    boolean existsById(String cmp);
    long count();
}
