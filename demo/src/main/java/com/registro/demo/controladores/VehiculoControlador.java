package com.registro.demo.controladores;

import com.registro.demo.entidades.Vehiculo;
import com.registro.demo.servicios.VehiculoServicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/vehiculos")
public class VehiculoControlador {

    @Autowired
    private VehiculoServicio vehiculoServicio;

    // Registra un nuevo vehículo
    @PostMapping
    public Vehiculo guardar(@RequestBody Vehiculo vehiculo) {
        return vehiculoServicio.guardar(vehiculo);
    }

    // Lista todos los vehículos
    @GetMapping
    public List<Vehiculo> listar() {
        return vehiculoServicio.listar();
    }

    // Busca un vehículo por id
    @GetMapping("/{id}")
    public Optional<Vehiculo> buscarPorId(@PathVariable Long id) {
        return vehiculoServicio.buscarPorId(id);
    }

    // Actualiza la información del vehículo
    @PutMapping
    public Vehiculo actualizar(@RequestBody Vehiculo vehiculo) {
        return vehiculoServicio.actualizar(vehiculo);
    }

    // Elimina un vehículo por id
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        vehiculoServicio.eliminar(id);
    }
}
