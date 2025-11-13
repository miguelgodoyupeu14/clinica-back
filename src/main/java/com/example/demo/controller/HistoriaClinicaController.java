package com.example.demo.controller;

import com.example.demo.entity.HistoriaClinica;
import com.example.demo.service.HistoriaClinicaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/historias-clinicas")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:*", "http://127.0.0.1:*"})
public class HistoriaClinicaController {
    private final HistoriaClinicaService historiaClinicaService;

    @GetMapping
    public ResponseEntity<List<HistoriaClinica>> readAll() {
        try {
            List<HistoriaClinica> historias = historiaClinicaService.readAll();
            if (historias.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(historias, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping
    public ResponseEntity<HistoriaClinica> crear(@Valid @RequestBody HistoriaClinica historiaClinica) {
        try {
            HistoriaClinica h = historiaClinicaService.create(historiaClinica);
            return new ResponseEntity<>(h, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<HistoriaClinica> getHistoriaClinicaById(@PathVariable("id") Long id) {
        try {
            HistoriaClinica h = historiaClinicaService.read(id);
            if (h != null) {
                return new ResponseEntity<>(h, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteHistoriaClinica(@PathVariable("id") Long id) {
        try {
            historiaClinicaService.delete(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<HistoriaClinica> updateHistoriaClinica(@PathVariable("id") Long id, @Valid @RequestBody HistoriaClinica historiaClinica) {
        HistoriaClinica h = historiaClinicaService.read(id);
        if (h != null) {
            return new ResponseEntity<>(historiaClinicaService.update(historiaClinica), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
