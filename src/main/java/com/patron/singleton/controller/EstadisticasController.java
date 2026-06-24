package com.patron.singleton.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.patron.singleton.service.EstadisticasService;

import lombok.RequiredArgsConstructor;



@RestController
@RequiredArgsConstructor
public class EstadisticasController {
    private final EstadisticasService estadisticasService;

    @GetMapping("/estadisticas")
    public int obtenerEstadisticas() {
        return estadisticasService.obtenerTotalConsultas();
    }
}
