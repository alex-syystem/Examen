package com.registro.demo.controladores;

import com.registro.demo.entidades.Conductor;
import com.registro.demo.servicios.ConductorServicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/conductores")
public class ConductorControlador {

    @Autowired
    private ConductorServicio conductorServicio;

    // Registra un nuevo conductor
    @PostMapping
    public Conductor guardar(@RequestBody Conductor conductor) {
        return conductorServicio.guardar(conductor);
    }

    // Lista todos los conductores
    @GetMapping
    public List<Conductor> listar() {
        return conductorServicio.listar();
    }

    // Busca un conductor por cédula
    @GetMapping("/{cedula}")
    public Optional<Conductor> buscarPorId(@PathVariable String cedula) {
        return conductorServicio.buscarPorId(cedula);
    }

    // Actualiza la información del conductor
    @PutMapping
    public Conductor actualizar(@RequestBody Conductor conductor) {
        return conductorServicio.actualizar(conductor);
    }

    // Elimina un conductor por cédula
    @DeleteMapping("/{cedula}")
    public void eliminar(@PathVariable String cedula) {
        conductorServicio.eliminar(cedula);
    }
}
