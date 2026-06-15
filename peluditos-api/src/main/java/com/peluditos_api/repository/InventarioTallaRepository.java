package com.peluditos_api.repository;

import com.peluditos_api.model.InventarioTalla;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InventarioTallaRepository extends JpaRepository<InventarioTalla, Integer> {
    // Método personalizado para buscar las tallas de una bandana específica
    List<InventarioTalla> findByIdBandana(Integer idBandana);
}
 