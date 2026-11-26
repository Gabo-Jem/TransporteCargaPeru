package com.transporte.demo.controller;

import com.transporte.demo.analytics.ViajeAnalyticsService;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AnalisisController {

    private final ViajeAnalyticsService analyticsService;

    public AnalisisController(ViajeAnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/analisis")
    public String mostrarAnalisis(Model model) {

        Dataset<Row> viajes = analyticsService.obtenerViajes();

        long totalViajes = viajes.count();

        model.addAttribute("totalViajes", totalViajes);
        model.addAttribute("titulo", "Análisis de transporte");
        model.addAttribute("pagina", "analisis");

        return "layout";
    }
}