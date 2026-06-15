package com.peluditos_api.controller;

import com.peluditos_api.model.Material;
import com.peluditos_api.repository.MaterialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/materiales")
@CrossOrigin(origins = "*")
public class MaterialController {

    @Autowired
    private MaterialRepository materialRepository;

    // Ruta para que tu pantalla liste los materiales en el select (Algodón,
    // Poliéster, etc.)
    @GetMapping
    public List<Material> listarMateriales() {
        return materialRepository.findAll();
    }

    // Ruta por si se necesita guardar un material nuevo
    @PostMapping
    public Material guardarMaterial(@RequestBody Material material) {
        return materialRepository.save(material);
    }
}
