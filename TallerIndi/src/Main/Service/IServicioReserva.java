package Main.Service;

import Main.Clases.Reserva;

public interface IServicioReserva {
    Reserva hacerReserva(Reserva reserva);
    double calcularTotal(Reserva reserva);
    void mostrarReserva(Reserva reserva);
}