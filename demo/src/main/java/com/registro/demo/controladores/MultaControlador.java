package com.registro.demo.controladores;

import com.registro.demo.entidades.Multa;
import com.registro.demo.enums.EstadoMulta;
import com.registro.demo.servicios.MultaServicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/multas")
public class MultaControlador {

    @Autowired
    private MultaServicio multaServicio;

    // Registra una nueva multa
    @PostMapping
    public Multa guardar(@RequestBody Multa multa) {
        return multaServicio.guardar(multa);
    }

    // Lista todas las multas
    @GetMapping
    public List<Multa> listar() {
        return multaServicio.listar();
    }

    // Busca una multa por id
    @GetMapping("/{id}")
    public Optional<Multa> buscarPorId(@PathVariable Long id) {
        return multaServicio.buscarPorId(id);
    }

    // Actualiza la información de la multa
    @PutMapping
    public Multa actualizar(@RequestBody Multa multa) {
        return multaServicio.actualizar(multa);
    }

    // Elimina una multa por id
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        multaServicio.eliminar(id);
    }


    // Busca multas por estado
    @GetMapping("/estado/{estado}")
    public List<Multa> buscarPorEstado(@PathVariable EstadoMulta estado) {
        return multaServicio.buscarPorEstado(estado);
    }
}
