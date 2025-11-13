package com.example.demo.service;

import com.example.demo.entity.Medico;
import java.util.List;

public interface MedicoService {
    Medico create(Medico medico);
    Medico update(Medico medico);
    void delete(String cmp);
    Medico read(String cmp);
    List<Medico> readAll();
}
