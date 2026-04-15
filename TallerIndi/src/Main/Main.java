package Main;

import Main.Clases.Cliente;
import Main.Clases.Empleado;
import Main.Clases.Reserva;
import Main.Model.Habitacion;
import Main.Model.Hostal;

public class Main {
    public static void main(String[] args) {

        // Crear hostal
        Hostal hostal = new Hostal();

        // Agregar habitaciones
        hostal.anadirHabitaciones(new Habitacion("101", 1, 20, true));
        hostal.anadirHabitaciones(new Habitacion("102", 2, 35, true));
        hostal.anadirHabitaciones(new Habitacion("103", 3, 50, false));
        hostal.anadirHabitaciones(new Habitacion("104", 2, 40, true));

        // Mostrar habitaciones
        hostal.mostrarHabitaciones();

        // Crear cliente
        Cliente cliente1 = new Cliente("Marvin", "Valle", "+505 4569-7123");

        // Crear empleado
        Empleado empleado1 = new Empleado("Carlos");

        // Buscar habitación disponible de 2 camas
        Habitacion habitacionDisponible = hostal.buscarHabitacion(2);

        if (habitacionDisponible != null) {
            Reserva reserva1 = new Reserva(3, cliente1, habitacionDisponible);

            Reserva reservaRealizada = empleado1.hacerReserva(reserva1);
            empleado1.mostrarReserva(reservaRealizada);
        } else {
            System.out.println("No hay habitaciones disponibles con esa cantidad de camas.");
        }

        // Mostrar habitaciones después de reservar
        hostal.mostrarHabitaciones();
    }
}