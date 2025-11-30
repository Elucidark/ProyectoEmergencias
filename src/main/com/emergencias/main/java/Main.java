package main.java;

import com.emergencias.controller.EmergencyManager;
import com.emergencias.model.UserData;

public class Main {

    public static void main(String[] args) {

        UserData user = new UserData("Alex", "600123456");

        EmergencyManager controller = new EmergencyManager();

        controller.procesarEmergencia(
                "Incendio",
                "Calle Falsa 123",
                user
        );
    }
}
