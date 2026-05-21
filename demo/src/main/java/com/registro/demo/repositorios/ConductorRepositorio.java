package com.registro.demo.repositorios;

import com.registro.demo.entidades.Conductor;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConductorRepositorio extends JpaRepository<Conductor, String> {

}
