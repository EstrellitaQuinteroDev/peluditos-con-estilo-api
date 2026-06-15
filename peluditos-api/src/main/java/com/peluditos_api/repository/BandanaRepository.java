package com.peluditos_api.repository;

import com.peluditos_api.model.Bandana;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BandanaRepository extends JpaRepository<Bandana, Integer> {
    // Aquí heredamos los métodos automáticos de búsqueda, guardado y eliminación
}
