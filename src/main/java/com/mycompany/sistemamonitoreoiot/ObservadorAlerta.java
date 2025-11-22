package com.mycompany.sistemamonitoreoiot;

public interface ObservadorAlerta {
    void actualizar(Alerta alerta);
    String obtenerTipoObservador();
}
