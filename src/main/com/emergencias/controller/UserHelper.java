package com.emergencias.controller;

import com.emergencias.model.EmergencyEvent;
import com.emergencias.model.UserData;

public class UserHelper {

    // Muestra la información del usuario de un evento
    public void mostrarInfoUsuario(EmergencyEvent event) {
        UserData usuario = event.getUsuario();
        System.out.println("Información del usuario:");
        System.out.println("Nombre: " + usuario.getNombre());
        System.out.println("Teléfono: " + usuario.getTelefono());
    }

    public void actualizarTelefono(EmergencyEvent event, String nuevoTelefono) {
        UserData usuario = event.getUsuario();
        System.out.println("Actualmente no hay setter en UserData para modificar el teléfono.");
    }
}
