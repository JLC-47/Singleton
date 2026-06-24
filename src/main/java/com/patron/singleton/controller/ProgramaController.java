package com.patron.singleton.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.patron.singleton.service.EstadisticasService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ProgramaController {
    private final EstadisticasService estadisticasService;



    @GetMapping("/programas")
    public String obtenerProgramas() {
        estadisticasService.incrementarConsultas();
        return "Lista de programas";
    }
}
