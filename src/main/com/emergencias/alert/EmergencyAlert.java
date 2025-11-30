package com.emergencias.alert;

import com.emergencias.model.EmergencyEvent;
import java.io.FileWriter;
import java.io.IOException;

public class EmergencyAlert {

    private static final String ALERT_FILE = "src/main/com/emergencias/main/resources/alertas.txt";


    public void sendAlert(EmergencyEvent event) {
        if (event == null) {
            System.out.println("No hay evento de emergencia para enviar.");
            return;
        }

        System.out.println("=== ALERTA ENVIADA ===");
        System.out.println("🚨 EMERGENCIA 🚨");
        System.out.println("Tipo: " + event.getTipo());
        System.out.println("Ubicación: " + event.getUbicacion());
        System.out.println("Usuario: " + event.getUsuario());

        try (FileWriter writer = new FileWriter(ALERT_FILE, true)) {
            writer.write("Tipo: " + event.getTipo() +
                    ", Ubicación: " + event.getUbicacion() +
                    ", Usuario: " + event.getUsuario() + "\n");
        } catch (IOException e) {
            System.err.println("Error al guardar la alerta: " + e.getMessage());
        }
    }
}

