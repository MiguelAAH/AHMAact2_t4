package com.tarea1.actividad1.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Arrays;
import java.util.List;

@RestController
public class UtilidadesController {

    @GetMapping("/materias")
    public List<String> obtenerMaterias() {
        return Arrays.asList(
                "Programación Web",
                "Administración de Bases de Datos",
                "Conmutación y Enrutamiento de Redes");
    }
}