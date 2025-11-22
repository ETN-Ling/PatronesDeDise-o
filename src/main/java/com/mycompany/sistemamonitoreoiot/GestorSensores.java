package com.mycompany.sistemamonitoreoiot;

import java.util.*;
import java.util.concurrent.*;

public class GestorSensores {
    private static GestorSensores instancia;
    private Map<String, Sensor> sensores;
    
    private GestorSensores() {
        this.sensores = new ConcurrentHashMap<>();
        System.out.println("🔧 Gestor de Sensores inicializado");
    }
    
    public static GestorSensores obtenerInstancia() {
        if (instancia == null) {
            synchronized (GestorSensores.class) {
                if (instancia == null) {
                    instancia = new GestorSensores();
                }
            }
        }
        return instancia;
    }

    public void registrarSensor(Sensor sensor) {
        sensores.put(sensor.getId(), sensor);
        System.out.println("✅ Sensor registrado: " + sensor.getId() + " en " + sensor.getUbicacion());
    }
    
    public void actualizarValorSensor(String idSensor, double nuevoValor) {
        Sensor sensor = sensores.get(idSensor);
        if (sensor != null) {
            sensor.setValor(nuevoValor);
            sensor.setUltimaActualizacion(new Date());
            System.out.println("📊 Sensor " + idSensor + " actualizado: " + nuevoValor);
            
            // Notificar a los observadores
            NotificadorAlertas.obtenerInstancia().verificarYNotificar(sensor);
        } else {
            System.out.println("❌ Sensor no encontrado: " + idSensor);
        }
    }
    
    public Sensor obtenerSensor(String idSensor) {
        return sensores.get(idSensor);
    }
    
    public void eliminarSensor(String idSensor) {
        sensores.remove(idSensor);
        System.out.println("🗑️ Sensor eliminado: " + idSensor);
    }
    
    public List<Sensor> obtenerTodosSensores() {
        return new ArrayList<>(sensores.values());
    }
    
    public int obtenerCantidadSensores() {
        return sensores.size();
    }
    
    public List<Sensor> obtenerSensoresPorTipo(String tipo) {
        List<Sensor> filtrados = new ArrayList<>();
        for (Sensor sensor : sensores.values()) {
            if (sensor.getTipo().equalsIgnoreCase(tipo)) {
                filtrados.add(sensor);
            }
        }
        System.out.println("Sensores encontrados del tipo '" + tipo + "': " + filtrados.size());
        return filtrados;
    }

    public Map<String, Object> obtenerEstadisticas() {
        Map<String, Object> stats = new HashMap<>();
        
        int total = sensores.size();
        stats.put("total_sensores", total);
        
        // Conteo de sensores por tipo
        Map<String, Integer> porTipo = new HashMap<>();
        Date ultimaActualizacion = null;
        
        for (Sensor sensor : sensores.values()) {
            // Conteo por tipo
            porTipo.put(sensor.getTipo(),
                porTipo.getOrDefault(sensor.getTipo(), 0) + 1);
            
            // Última actualización global
            if (ultimaActualizacion == null ||
                sensor.getUltimaActualizacion().after(ultimaActualizacion)) {
                ultimaActualizacion = sensor.getUltimaActualizacion();
            }
        }
        
        stats.put("sensores_por_tipo", porTipo);
        stats.put("ultima_actualizacion", ultimaActualizacion);
        
        System.out.println("Estadísticas generadas: " + stats);
        return stats;
    }
}
