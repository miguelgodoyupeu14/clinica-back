package com.example.demo.dao.impl;

import com.example.demo.dao.MedicoDao;
import com.example.demo.entity.Medico;
import com.example.demo.repository.MedicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class MedicoDaoImpl implements MedicoDao {
    private final MedicoRepository medicoRepository;

    @Override
    public Medico save(Medico medico) {
        return medicoRepository.save(medico);
    }

    @Override
    public Optional<Medico> findById(String cmp) {
        return medicoRepository.findById(cmp);
    }

    @Override
    public List<Medico> findAll() {
        return medicoRepository.findAll();
    }

    @Override
    public void deleteById(String cmp) {
        medicoRepository.deleteById(cmp);
    }

    @Override
    public boolean existsById(String cmp) {
        return medicoRepository.existsById(cmp);
    }

    @Override
    public long count() {
        return medicoRepository.count();
    }
}
