package com.transporte.demo.controller;

import com.transporte.demo.model.Viaje;
import com.transporte.demo.service.ViajeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ViajeController {

    private final ViajeService viajeService;

    public ViajeController(ViajeService viajeService) {
        this.viajeService = viajeService;
    }

    // PANEL PRINCIPAL
    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("titulo", "Panel de control");
        model.addAttribute("pagina", "inicio");

        return "layout";
    }

    // LISTAR VIAJES
    @GetMapping("/viajes")
    public String listarViajes(Model model) {
        model.addAttribute("viajes", viajeService.listarViajes());
        model.addAttribute("titulo", "Gestión de viajes");
        model.addAttribute("pagina", "viajes");

        return "layout";
    }

    // FORMULARIO PARA REGISTRAR VIAJE
    @GetMapping("/viajes/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("viaje", new Viaje());
        model.addAttribute("titulo", "Registrar nuevo viaje");
        model.addAttribute("pagina", "formulario");

        return "layout";
    }

    // GUARDAR VIAJE
    @PostMapping("/viajes/guardar")
    public String guardarViaje(@ModelAttribute Viaje viaje) {
        viajeService.guardarViaje(viaje);

        return "redirect:/viajes";
    }

    // ELIMINAR VIAJE
    @GetMapping("/viajes/eliminar/{id}")
    public String eliminarViaje(@PathVariable String id) {
        viajeService.eliminarViaje(id);

        return "redirect:/viajes";
    }
}