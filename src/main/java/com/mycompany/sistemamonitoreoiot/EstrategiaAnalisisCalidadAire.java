package com.mycompany.sistemamonitoreoiot;

import java.util.*;

public class EstrategiaAnalisisCalidadAire implements EstrategiaAnalisis {

    @Override
    public Alerta analizar(Sensor sensor) {

        if (!"calidad_aire".equals(sensor.getTipo())) return null;

        double valor = sensor.getValor(); // valor AQI

        if (valor > 200) {
            return new Alerta(
                sensor.getId(),
                "🌫️ CALIDAD DE AIRE MUY MALA (AQI: " + valor + ") en " + sensor.getUbicacion(),
                NivelAlerta.CRITICO,
                new Date()
            );
        } else if (valor > 150) {
            return new Alerta(
                sensor.getId(),
                "️ Calidad de aire mala (AQI: " + valor + ") en " + sensor.getUbicacion(),
                NivelAlerta.ADVERTENCIA,
                new Date()
            );
        } else if (valor > 100) {
            return new Alerta(
                sensor.getId(),
                "ℹ️ Calidad de aire moderada (AQI: " + valor + ") en " + sensor.getUbicacion(),
                NivelAlerta.INFORMATIVO,
                new Date()
            );
        }

        return null;
    }
}
