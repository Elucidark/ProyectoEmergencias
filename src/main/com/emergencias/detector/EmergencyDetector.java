package com.emergencias.detector;

import com.emergencias.model.EmergencyEvent;
import com.emergencias.model.UserData;

public class EmergencyDetector {

    public EmergencyEvent detectarEmergencia(String tipo, String ubicacion, UserData user) {
        return new EmergencyEvent(tipo, ubicacion, user);
    }
}
