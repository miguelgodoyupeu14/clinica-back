package com.example.demo.controller;

import com.example.demo.entity.Medico;
import com.example.demo.service.MedicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicos")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:*", "http://127.0.0.1:*"})
public class MedicoController {
    private final MedicoService medicoService;

    @GetMapping
    public ResponseEntity<List<Medico>> readAll() {
        try {
            List<Medico> medicos = medicoService.readAll();
            if (medicos.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(medicos, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping
    public ResponseEntity<Medico> crear(@Valid @RequestBody Medico medico) {
        try {
            Medico m = medicoService.create(medico);
            return new ResponseEntity<>(m, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{cmp}")
    public ResponseEntity<Medico> getMedicoById(@PathVariable("cmp") String cmp) {
        try {
            Medico m = medicoService.read(cmp);
            if (m != null) {
                return new ResponseEntity<>(m, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{cmp}")
    public ResponseEntity<HttpStatus> deleteMedico(@PathVariable("cmp") String cmp) {
        try {
            medicoService.delete(cmp);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{cmp}")
    public ResponseEntity<Medico> updateMedico(@PathVariable("cmp") String cmp, @Valid @RequestBody Medico medico) {
        Medico m = medicoService.read(cmp);
        if (m != null) {
            return new ResponseEntity<>(medicoService.update(medico), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
