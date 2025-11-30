package com.emergencias.controller;

import com.emergencias.alert.EmergencyAlert;
import com.emergencias.detector.EmergencyDetector;
import com.emergencias.model.EmergencyEvent;
import com.emergencias.model.UserData;

public class EmergencyManager {

    private EmergencyDetector detector;
    private EmergencyAlert alert;

    public EmergencyManager() {
        detector = new EmergencyDetector();
        alert = new EmergencyAlert();
    }

    public void procesarEmergencia(String tipo, String ubicacion, UserData user) {
        EmergencyEvent evento = detector.detectarEmergencia(tipo, ubicacion, user);
        alert.enviarAlerta(evento);
    }
}

