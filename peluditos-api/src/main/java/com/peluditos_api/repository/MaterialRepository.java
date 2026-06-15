package com.peluditos_api.repository;

import com.peluditos_api.model.Material;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MaterialRepository extends JpaRepository<Material, Integer> {
    // Hereda los métodos automáticos para buscar y guardar materiales
}
