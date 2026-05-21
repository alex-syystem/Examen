package com.registro.demo.repositorios;

import com.registro.demo.entidades.Multa;
import com.registro.demo.enums.EstadoMulta;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MultaRepositorio extends JpaRepository<Multa, Long> {

    // Busca multas según su estado
    List<Multa> findByEstado(EstadoMulta estado);
}