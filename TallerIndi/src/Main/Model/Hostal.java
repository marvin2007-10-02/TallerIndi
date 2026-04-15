package Main.Model;

import java.util.ArrayList;
import java.util.List;

public class Hostal {
    private List<Habitacion> habitaciones;

    public Hostal() {
        habitaciones = new ArrayList<>();
    }

    public void anadirHabitaciones(Habitacion h) {
        habitaciones.add(h);
    }

    public Habitacion buscarHabitacion(int camas) {
        for (Habitacion h : habitaciones) {
            if (h.getNumCamas() == camas && h.isDisponible()) {
                return h;
            }
        }
        return null;
    }

    public void mostrarHabitaciones() {
        System.out.println("\n=== Habitaciones del hostal ===");
        for (Habitacion h : habitaciones) {
            System.out.println(h);
        }
    }
}