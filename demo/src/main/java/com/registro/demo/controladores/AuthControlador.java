package com.registro.demo.controladores;

import com.registro.demo.dto.LoginRequest;

import com.registro.demo.entidades.Conductor;

import com.registro.demo.repositorios.ConductorRepositorio;

import com.registro.demo.seguridad.JwtUtil;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Tag(
        name = "Autenticación",
        description = "Operaciones de login"
)

@RestController
@RequestMapping("/auth")
public class AuthControlador {

    @Autowired
    private ConductorRepositorio conductorRepositorio;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // Permite iniciar sesión
    @Operation(summary = "Iniciar sesión")
    @PostMapping("/login")
    public Map<String, String> login(
            @RequestBody LoginRequest request
    ) {

        Conductor conductor = conductorRepositorio
                .findById(request.getCedula())

                .orElseThrow(() ->
                        new RuntimeException(
                                "Conductor no encontrado"
                        )
                );

        if (!passwordEncoder.matches(
                request.getPassword(),
                conductor.getPassword()
        )) {

            throw new RuntimeException(
                    "Contraseña incorrecta"
            );
        }

        String token = jwtUtil.generarToken(
                conductor.getCedula()
        );

        return Map.of(

                "token", token,

                "cedula",
                conductor.getCedula(),

                "nombre",
                conductor.getNombreCompleto()
        );
    }
}
