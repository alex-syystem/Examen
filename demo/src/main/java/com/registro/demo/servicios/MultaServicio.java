package com.registro.demo.servicios;


import com.registro.demo.entidades.Multa;
import com.registro.demo.enums.EstadoMulta;
import com.registro.demo.repositorios.MultaRepositorio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MultaServicio {

    @Autowired
    private MultaRepositorio multaRepositorio;

    // Guarda una nueva multa
    public Multa guardar(Multa multa) {
        return multaRepositorio.save(multa);
    }

    // Lista todas las multas
    public List<Multa> listar() {
        return multaRepositorio.findAll();
    }

    // Busca una multa por id
    public Optional<Multa> buscarPorId(Long id) {
        return multaRepositorio.findById(id);
    }

    // Actualiza la información de la multa
    public Multa actualizar(Multa multa) {
        return multaRepositorio.save(multa);
    }

    // Elimina una multa por id
    public void eliminar(Long id) {
        multaRepositorio.deleteById(id);
    }

    // Lista multas por estado
    public List<Multa> buscarPorEstado(EstadoMulta estado) {
        return multaRepositorio.findByEstado(estado);
    }
}
