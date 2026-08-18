package com.CRUD.produccion.controller;

import com.CRUD.produccion.model.Produccion;
import com.CRUD.produccion.repository.ProduccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/produccion")
public class ProduccionController {

    @Autowired
    private ProduccionRepository produccionRepository;

    // ==============================
    // MOSTRAR FORMULARIO NUEVO
    // ==============================
    @GetMapping
    public String mostrarFormulario(Model model) {

        model.addAttribute("produccion", new Produccion());

        return "formularioproduccion";
    }

    // ==============================
    // GUARDAR PRODUCCIÓN
    // ==============================
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Produccion produccion) {

        produccionRepository.save(produccion);

        return "redirect:/produccion/lista";
    }

    // ==============================
    // MOSTRAR LISTA
    // ==============================
    @GetMapping("/lista")
    public String mostrarLista(Model model) {

        List<Produccion> producciones =
                produccionRepository.findAll();

        model.addAttribute("producciones", producciones);

        return "lista";
    }

    // ==============================
    // MOSTRAR FORMULARIO PARA EDITAR
    // ==============================
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        Produccion produccion =
                produccionRepository.findById(id).orElse(null);

        if (produccion == null) {
            return "redirect:/produccion/lista";
        }

        model.addAttribute("produccion", produccion);

        return "formularioproduccion";
    }

    // ==============================
    // ELIMINAR
    // ==============================
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {

        produccionRepository.deleteById(id);

        return "redirect:/produccion/lista";
    }
}