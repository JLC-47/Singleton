package com.patron.singleton.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.patron.singleton.service.EstadisticasService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class InstructorController {
    private final EstadisticasService estadisticasService;


    @GetMapping("/instructores")
    public String obtenerInstructores() {
        estadisticasService.incrementarConsultas();
        return "Lista de instructores";
    }
}
