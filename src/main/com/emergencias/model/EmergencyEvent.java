package com.emergencias.model;

public class EmergencyEvent {

    private String tipo;
    private String ubicacion;
    private UserData usuario;   // ahora es UserData, no String

    public EmergencyEvent(String tipo, String ubicacion, UserData usuario) {
        this.tipo = tipo;
        this.ubicacion = ubicacion;
        this.usuario = usuario;
    }

    public String getTipo() {
        return tipo;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public UserData getUsuario() {
        return usuario;
    }

    @Override
    public String toString() {
        return "🚨 EMERGENCIA 🚨\n" +
                "Tipo: " + tipo +
                "\nUbicación: " + ubicacion +
                "\nUsuario: " + usuario.getNombre() +
                " (" + usuario.getTelefono() + ")";
    }
}
