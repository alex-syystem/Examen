package com.registro.demo.entidades;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "vehiculos")
@Getter
@Setter
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La placa no puede estar vacía")
    @Pattern(
        regexp = "^[A-Z]{3}-\\d{4}$",
        message = "La placa debe tener formato ABC-1234"
    )
    @Column(nullable = false, unique = true, length = 8)
    private String placa;

    @NotBlank(message = "La marca no puede estar vacía")
    @Size(max = 50, message = "La marca no puede superar 50 caracteres")
    @Column(nullable = false, length = 50)
    private String marca;

    @NotBlank(message = "El modelo no puede estar vacío")
    @Size(max = 50, message = "El modelo no puede superar 50 caracteres")
    @Column(nullable = false, length = 50)
    private String modelo;

    @NotNull(message = "El año es obligatorio")
    @Min(value = 1950, message = "El año no puede ser menor a 1950")
    @Max(value = 2026, message = "El año no puede ser mayor al actual")
    @Column(nullable = false)
    private Integer anio;

    @NotBlank(message = "El color no puede estar vacío")
    @Column(nullable = false, length = 30)
    private String color;

    @ManyToOne
    @JoinColumn(name = "conductor_cedula")
    @JsonBackReference
    private Conductor conductor;

    @OneToMany(mappedBy = "vehiculo")
    @JsonManagedReference
    private List<Multa> multas = new ArrayList<>();
}