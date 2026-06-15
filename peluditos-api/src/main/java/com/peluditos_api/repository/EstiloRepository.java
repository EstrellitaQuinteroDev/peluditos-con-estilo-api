package com.peluditos_api.repository;

import com.peluditos_api.model.Estilo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstiloRepository extends JpaRepository<Estilo, Integer> {
    // Esta interfaz hereda de forma automática los métodos para buscar y guardar en
    // la tabla estilos
}
