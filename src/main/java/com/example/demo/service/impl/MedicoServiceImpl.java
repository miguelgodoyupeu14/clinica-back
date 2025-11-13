package com.example.demo.service.impl;

import com.example.demo.dao.MedicoDao;
import com.example.demo.entity.Medico;
import com.example.demo.service.MedicoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MedicoServiceImpl implements MedicoService {
    private final MedicoDao medicoDao;

    @Override
    public Medico create(Medico medico) {
        return medicoDao.save(medico);
    }

    @Override
    public Medico update(Medico medico) {
        if (!medicoDao.existsById(medico.getCmp())) {
            throw new RuntimeException("Medico no encontrado con CMP: " + medico.getCmp());
        }
        return medicoDao.save(medico);
    }

    @Override
    public void delete(String cmp) {
        if (!medicoDao.existsById(cmp)) {
            throw new RuntimeException("Medico no encontrado con CMP: " + cmp);
        }
        medicoDao.deleteById(cmp);
    }

    @Override
    public Medico read(String cmp) {
        return medicoDao.findById(cmp).orElse(null);
    }

    @Override
    public List<Medico> readAll() {
        return medicoDao.findAll();
    }
}
