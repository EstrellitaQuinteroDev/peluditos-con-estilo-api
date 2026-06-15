package com.peluditos_api.controller;

import com.peluditos_api.model.Estilo;
import com.peluditos_api.repository.EstiloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estilos")
@CrossOrigin(origins = "*")
public class EstiloController {

    @Autowired
    private EstiloRepository estiloRepository;

    // Ruta para listar todos los estilos en los selects de tu pantalla
    @GetMapping
    public List<Estilo> listarEstilos() {
        return estiloRepository.findAll();
    }

    // Ruta para crear un nuevo estilo con el botón "+"
    @PostMapping
    public Estilo guardarEstilo(@RequestBody Estilo estilo) {
        return estiloRepository.save(estilo);
    }
}
