package com.mycompany.sistemamonitoreoiot;

import java.util.*;

public class NotificadorAlertas implements SujetoAlerta {
    private static NotificadorAlertas instancia;
    private List<ObservadorAlerta> observadores;
    private EstrategiaAnalisis estrategia;
    
    private NotificadorAlertas() {
        this.observadores = new ArrayList<>();
        this.estrategia = new EstrategiaAnalisisBasica(); // estrategia por defecto
        System.out.println("🔔 Notificador de Alertas inicializado");
    }
    
    public static NotificadorAlertas obtenerInstancia() {
        if (instancia == null) {
            synchronized (NotificadorAlertas.class) {
                if (instancia == null) {
                    instancia = new NotificadorAlertas();
                }
            }
        }
        return instancia;
    }

    public List<ObservadorAlerta> obtenerObservadores() {
        return List.copyOf(observadores);
    }

    private boolean yaRegistrado(ObservadorAlerta observador) {
        for (ObservadorAlerta obs : observadores) {
            if (obs.getClass().equals(observador.getClass())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void registrarObservador(ObservadorAlerta observador) {

        // Validación para evitar duplicados por tipo de observador
        if (yaRegistrado(observador)) {
            System.out.println("OBSERVADOR YA REGISTRADO: " + observador.obtenerTipoObservador());
            return;
        }

        observadores.add(observador);
        System.out.println("Observador registrado: " + observador.obtenerTipoObservador());
    }
    
    @Override
    public void eliminarObservador(ObservadorAlerta observador) {
        if (observadores.removeIf(o -> o.getClass().equals(observador.getClass()))) {
            System.out.println("Observador eliminado: " + observador.obtenerTipoObservador());
        } else {
            System.out.println("No existía un observador de tipo: " + observador.obtenerTipoObservador());
        }
    }
    
    @Override
    public void notificarObservadores(Alerta alerta) {
        System.out.println("\nNotificando " + observadores.size() + " observadores...");
        for (ObservadorAlerta observador : observadores) {
            observador.actualizar(alerta);
        }
    }
    
    public void establecerEstrategiaAnalisis(EstrategiaAnalisis estrategia) {
        this.estrategia = estrategia;
        System.out.println(" Estrategia de análisis cambiada: " + estrategia.getClass().getSimpleName());
    }

    public void verificarYNotificar(Sensor sensor) {
        Alerta alerta = estrategia.analizar(sensor);
        if (alerta != null) {
            notificarObservadores(alerta);
        }
    }

    public int obtenerCantidadObservadores() {
        return observadores.size();
    }
}
