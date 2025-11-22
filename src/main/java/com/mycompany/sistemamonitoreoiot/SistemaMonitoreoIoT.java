package com.mycompany.sistemamonitoreoiot;

import java.util.concurrent.ThreadLocalRandom;

public class SistemaMonitoreoIoT {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== INICIO SISTEMA MONITOREO IoT ===\n");

        GestorSensores gestor = GestorSensores.obtenerInstancia();
        NotificadorAlertas notificador = NotificadorAlertas.obtenerInstancia();

        notificador.registrarObservador(new NotificadorEmail());
        notificador.registrarObservador(new NotificadorDashboard());
        notificador.registrarObservador(new NotificadorSMS());
        notificador.registrarObservador(new RegistradorLogs());

        gestor.registrarSensor(new Sensor("TEMP-001", "temperatura", 25.0, "Sala Máquinas A"));
        gestor.registrarSensor(new Sensor("VIB-001", "vibracion", 1.5, "Motor Principal"));
        gestor.registrarSensor(new Sensor("ENER-001", "energia", 500.0, "Subestación Eléctrica"));
        gestor.registrarSensor(new Sensor("HUM-001", "humedad", 50.0, "Almacén Materiales"));
        gestor.registrarSensor(new Sensor("CAL-001", "calidad_aire", 80.0, "Oficina Central"));

        System.out.println("\n=== SIMULACIÓN DE LECTURAS ALEATORIAS ===\n");

        for (int i = 0; i < 5; i++) {
            // Temperatura
            double temp = ThreadLocalRandom.current().nextDouble(30.0, 90.0);
            notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisTemperatura());
            gestor.actualizarValorSensor("TEMP-001", temp);
            Thread.sleep(500);

            // Vibración
            double vib = ThreadLocalRandom.current().nextDouble(0.5, 7.0);
            notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisVibracion());
            gestor.actualizarValorSensor("VIB-001", vib);
            Thread.sleep(500);

            // Energía
            double energia = ThreadLocalRandom.current().nextDouble(400.0, 1500.0);
            notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisEnergia());
            gestor.actualizarValorSensor("ENER-001", energia);
            Thread.sleep(500);

            // Humedad
            double humedad = ThreadLocalRandom.current().nextDouble(10.0, 100.0);
            notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisHumedad());
            gestor.actualizarValorSensor("HUM-001", humedad);
            Thread.sleep(500);

            // Calidad de aire
            double aqi = ThreadLocalRandom.current().nextDouble(50.0, 250.0);
            notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisCalidadAire());
            gestor.actualizarValorSensor("CAL-001", aqi);
            Thread.sleep(500);

            System.out.println("\n--- Ciclo de actualización #" + (i+1) + " completado ---\n");
        }

        // Estadísticas finales
        System.out.println("\n=== ESTADÍSTICAS FINALES DEL SISTEMA ===");
        System.out.println("Sensores registrados: " + gestor.obtenerCantidadSensores());
        System.out.println("Observadores activos: " + notificador.obtenerCantidadObservadores());

        System.out.println("\n=== FIN SISTEMA MONITOREO IoT ===");
    }
}
