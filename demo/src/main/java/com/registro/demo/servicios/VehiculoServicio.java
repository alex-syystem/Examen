package com.registro.demo.servicios;

import com.registro.demo.entidades.Vehiculo;
import com.registro.demo.repositorios.VehiculoRepositorio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehiculoServicio {

    @Autowired
    private VehiculoRepositorio vehiculoRepositorio;

    // Guarda un nuevo vehículo
    public Vehiculo guardar(Vehiculo vehiculo) {
        return vehiculoRepositorio.save(vehiculo);
    }

    // Lista todos los vehículos
    public List<Vehiculo> listar() {
        return vehiculoRepositorio.findAll();
    }

    // Busca un vehículo por id
    public Optional<Vehiculo> buscarPorId(Long id) {
        return vehiculoRepositorio.findById(id);
    }

    // Actualiza la información del vehículo
    public Vehiculo actualizar(Vehiculo vehiculo) {
        return vehiculoRepositorio.save(vehiculo);
    }

    // Elimina un vehículo por id
    public void eliminar(Long id) {
        vehiculoRepositorio.deleteById(id);
    }
}