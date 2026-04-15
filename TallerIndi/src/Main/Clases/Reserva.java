package Main.Clases;

import Main.Model.Habitacion;

public class Reserva {
    private int dias;
    private double total;
    private Cliente cliente;
    private Habitacion habitacion;

    public Reserva(int dias, Cliente cliente, Habitacion habitacion) {
        this.dias = dias;
        this.cliente = cliente;
        this.habitacion = habitacion;
        this.total = 0;
    }

    public int getDias() {
        return dias;
    }

    public double getTotal() {
        return total;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "Cliente: " + cliente +
                "\nHabitacion: " + habitacion.getNumHabitacion() +
                "\nDias: " + dias +
                "\nTotal: $" + total;
    }
}
