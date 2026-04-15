package Main.Clases;

import Main.Service.IServicioReserva;

public class Empleado implements IServicioReserva {
    private String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public Reserva hacerReserva(Reserva reserva) {
        if (reserva.getHabitacion().isDisponible()) {
            reserva.getHabitacion().setDisponible(false);
            reserva.setTotal(calcularTotal(reserva));
            System.out.println(nombre + " ha registrado la reserva.");
            return reserva;
        } else {
            System.out.println("La habitacion no esta disponible.");
            return null;
        }
    }

    @Override
    public double calcularTotal(Reserva reserva) {
        return reserva.getHabitacion().getPrecio() * reserva.getDias();
    }

    @Override
    public void mostrarReserva(Reserva reserva) {
        if (reserva != null) {
            System.out.println("\n===== DETALLE DE RESERVA =====");
            System.out.println("Empleado que atendio: " + nombre);
            System.out.println(reserva);
        }
    }
}
