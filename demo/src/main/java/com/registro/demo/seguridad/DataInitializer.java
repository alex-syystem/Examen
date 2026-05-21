package com.registro.demo.seguridad;

import com.registro.demo.entidades.Conductor;
import com.registro.demo.repositorios.ConductorRepositorio;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.CommandLineRunner;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ConductorRepositorio conductorRepositorio;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        inicializarConductores();
    }

    // Crea conductores iniciales
    private void inicializarConductores() {

        crearConductorSiNoExiste(
                "0302800487",
                "Alex Xavier Tenelema",
                "alex123"
        );

        crearConductorSiNoExiste(
                "0101010101",
                "Andres",
                "andres123"
        );
    }

    // Registra conductores si no existen
    private void crearConductorSiNoExiste(
            String cedula,
            String nombre,
            String password
    ) {

        if (!conductorRepositorio.existsById(cedula)) {

            Conductor conductor = new Conductor();

            conductor.setCedula(cedula);
            conductor.setNombreCompleto(nombre);
            conductor.setTelefono("0999999999");
            conductor.setDireccion("Cuenca");
            conductor.setFechaRegistro(LocalDateTime.now());

            // Guarda contraseña encriptada
            conductor.setPassword(
                    passwordEncoder.encode(password)
            );

            conductorRepositorio.save(conductor);

            System.out.println("✅ Conductor creado: " + nombre);

        } else {

            System.out.println("ℹ️ El conductor ya existe: " + nombre);
        }
    }
}
