package com.registro.demo.servicios;


import com.registro.demo.entidades.Conductor;
import com.registro.demo.repositorios.ConductorRepositorio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConductorServicio {

    @Autowired
    private ConductorRepositorio conductorRepositorio;

    // Guarda un nuevo conductor
    public Conductor guardar(Conductor conductor) {
        return conductorRepositorio.save(conductor);
    }

    // Lista todos los conductores
    public List<Conductor> listar() {
        return conductorRepositorio.findAll();
    }

    // Busca un conductor por cédula
    public Optional<Conductor> buscarPorId(String cedula) {
        return conductorRepositorio.findById(cedula);
    }

    // Actualiza la información de un conductor
    public Conductor actualizar(Conductor conductor) {
        return conductorRepositorio.save(conductor);
    }

    // Elimina un conductor por cédula
    public void eliminar(String cedula) {
        conductorRepositorio.deleteById(cedula);
    }
}
