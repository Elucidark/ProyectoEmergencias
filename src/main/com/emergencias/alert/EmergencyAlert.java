package com.emergencias.alert;

import com.emergencias.model.EmergencyEvent;

public class EmergencyAlert {

    public void enviarAlerta(EmergencyEvent evento) {
        System.out.println("=== ALERTA ENVIADA ===");
        System.out.println(evento.toString());
    }
}

