package com.patron.singleton.service;

import org.springframework.stereotype.Service;

import lombok.Data;

@Service
@Data
public class EstadisticasService {
    private int totalConsultas = 0;

    public void incrementarConsultas() {
        totalConsultas++;
    }

    public int obtenerTotalConsultas() {
        return totalConsultas;
    }

}
