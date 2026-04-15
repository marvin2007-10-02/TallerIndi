package Main.Clases;

public class Cliente {
    private String nombre;
    private String apellido;
    private String numTel;

    public Cliente(String nombre, String apellido, String numTel) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.numTel = numTel;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getNumTel() {
        return numTel;
    }

    @Override
    public String toString() {
        return nombre + " " + apellido + " | Tel: " + numTel;
    }
}
