package com.patron.singleton.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.patron.singleton.service.EstadisticasService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class AprendizController {
    private final EstadisticasService estadisticasService;

    

    @GetMapping("/aprendices")
    public String obtenerAprendices() {
        estadisticasService.incrementarConsultas();
        return "Lista de aprendices";
    }
}
