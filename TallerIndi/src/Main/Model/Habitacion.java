package Main.Model;

public class Habitacion {
    private String numHabitacion;
    private int numCamas;
    private double precio;
    private boolean disponible;

    public Habitacion(String numHabitacion, int numCamas, double precio, boolean disponible) {
        this.numHabitacion = numHabitacion;
        this.numCamas = numCamas;
        this.precio = precio;
        this.disponible = disponible;
    }

    public String getNumHabitacion() {
        return numHabitacion;
    }

    public int getNumCamas() {
        return numCamas;
    }

    public double getPrecio() {
        return precio;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return "Habitacion " + numHabitacion +
                " | Camas: " + numCamas +
                " | Precio: $" + precio +
                " | Disponible: " + disponible;
    }
}