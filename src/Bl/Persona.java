package Bl;

public abstract class Persona {
    protected String nombre;
    protected String apellido;
    protected String carnet;
    protected boolean borrado;

    public Persona() {
    }

    public Persona(String nombre, String apellido, String carnet, boolean borrado) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.carnet = carnet;
        this.borrado = borrado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public boolean isBorrado() {
        return borrado;
    }

    public void setBorrado(boolean borrado) {
        this.borrado = borrado;
    }
}
