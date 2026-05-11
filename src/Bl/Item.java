package Bl;

import java.util.List;

public abstract class Item{
    protected String descripcion;
    protected boolean borrado;
    protected int cantidad;

    public Item() {
    }

    public Item(String descripcion, boolean borrado, int cantidad) {
        this.descripcion = descripcion;
        this.borrado = borrado;
        this.cantidad = cantidad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isBorrado() {
        return borrado;
    }

    public void setBorrado(boolean borrado) {
        this.borrado = borrado;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
    public static List<?> listarEstatico() {
        return null;
    }


}
