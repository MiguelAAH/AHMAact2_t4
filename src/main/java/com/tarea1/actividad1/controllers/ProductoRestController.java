package com.tarea1.actividad1.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tarea1.actividad1.dto.ProductoDTO;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoRestController {

    @PostMapping("/crear")
    public Map<String, Object> crearProductoRest(@RequestBody ProductoDTO productoDTO) {
        Map<String, Object> respuesta = new HashMap<>();

        respuesta.put("status", "success");
        respuesta.put("mensaje", "El producto DTO fue procesado correctamente como REST/JSON");
        respuesta.put("datosRecibidos", productoDTO);

        return respuesta;
    }
}