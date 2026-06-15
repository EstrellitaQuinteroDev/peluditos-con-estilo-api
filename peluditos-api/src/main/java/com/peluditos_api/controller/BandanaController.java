package com.peluditos_api.controller;

import com.peluditos_api.model.Bandana;
import com.peluditos_api.repository.BandanaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bandanas")
@CrossOrigin(origins = "*")
public class BandanaController {

    @Autowired
    private BandanaRepository bandanaRepository;

    // 1. LISTAR: Trae todas las bandanas para mostrarlas en la tabla principal
    @GetMapping
    public List<Bandana> listarTodas() {
        return bandanaRepository.findAll();
    }

    // 2. GUARDAR: Recibe los datos del formulario modal y los mete en MySQL
    @PostMapping
    public Bandana crear(@RequestBody Bandana bandana) {
        return bandanaRepository.save(bandana);
    }

    // 3. ELIMINAR: Recibe el ID por la URL y la borra de la BD
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        bandanaRepository.deleteById(id);
    }
}
