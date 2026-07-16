package com.tarea1.actividad1.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class IdentificacionController {

    @GetMapping("/proyecto")
    public String obtenerNombreProyecto() {
        return "Actividad 1 - Alonso Heredia Miguel Alberto";
    }

    @GetMapping("/mis-datos")
    public Map<String, Object> obtenerDatosPersonales() {
        Map<String, Object> datos = new HashMap<>();
        datos.put("nombre", "Miguel Alberto");
        datos.put("carrera", "Ingeniería en Sistemas Computacionales");
        datos.put("Tarea", "Actividad 1 - Introducción a Spring Boot");
        return datos;
    }
}