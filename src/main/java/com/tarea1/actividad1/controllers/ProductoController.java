package com.tarea1.actividad1.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.tarea1.actividad1.dto.ProductoDTO;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    // Lee la propiedad personalizada desde application.properties
    @Value("${config.proyecto.nombre}")
    private String nombreProyecto;

    // Generamos datos simulados para la ejecución de la app
    private List<ProductoDTO> obtenerProductosSimulados() {
        List<ProductoDTO> lista = new ArrayList<>();
        lista.add(new ProductoDTO(1L, "Laptop Dell", 15000.0, "Electronica"));
        lista.add(new ProductoDTO(2L, "Teclado Mecanico", 1200.0, "Accesorios"));
        lista.add(new ProductoDTO(3L, "Monitor 4K", 7500.0, "Electronica"));
        return lista;
    }

    // a) Lista elementos con Model y filtra usando @RequestParam
    @GetMapping("/lista")
    public String listarProductos(@RequestParam(name = "categoria", required = false) String categoria, Model model) {
        List<ProductoDTO> productos = obtenerProductosSimulados();

        if (categoria != null && !categoria.isEmpty()) {
            productos = productos.stream()
                    .filter(p -> p.getCategoria().equalsIgnoreCase(categoria))
                    .collect(Collectors.toList());
        }

        model.addAttribute("tituloProyecto", nombreProyecto);
        model.addAttribute("listaProductos", productos);
        return "lista-productos";
    }

    // Endpoint que usa @PathVariable para ver el detalle de un elemento por ID
    @GetMapping("/detalle/{id}")
    public String verDetalle(@PathVariable("id") Long id, Model model) {
        ProductoDTO producto = obtenerProductosSimulados().stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(new ProductoDTO(0L, "No encontrado", 0.0, "Ninguna"));

        model.addAttribute("producto", producto);
        return "detalle-producto";
    }

    // b) Vista con formulario usando @ModelAttribute
    @GetMapping("/formulario")
    public String mostrarFormulario(Model model) {
        model.addAttribute("nuevoProducto", new ProductoDTO());
        return "formulario-producto";
    }

    // Procesa los datos del formulario enviados por POST
    @PostMapping("/guardar")
    public String guardarProducto(@ModelAttribute("nuevoProducto") ProductoDTO producto, Model model) {
        model.addAttribute("productoGuardado", producto);
        return "resultado-formulario";
    }
}