package Logica;

import java.io.Serializable;
/**
 * Clase que representa un producto del inventario.
 * Contiene información como código, nombre y precio.
 * @author Morales
 * @author Montece
 * @author Ramos
 * @author Silva
 */
public abstract class Producto implements Serializable{
    private String nombre;
    private float precio;
    private int cantidad;
    private int codigo;
    private byte[] foto;
    
    /**
     * Constructor de la clase Producto.
     * 
     * @param codigo Código único del producto
     * @param nombre Nombre del producto
     * @param precio Precio del producto
     * @param cantidad Cantidad del Producto
     * @param foto Foto del Producto
     */
    public Producto(int codigo, String nombre, float precio, int cantidad, byte[] foto){
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.foto = foto;
    }

    public abstract void mostrarInfo();

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public byte[] getFoto() {
        return foto;
    }

    public void setFoto(byte[] foto) {
        this.foto = foto;
    }
      
}
