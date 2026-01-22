package Logica;

/**
 * Clase que representa un producto perecedero.
 * @author Morales
 * @author Montece
 * @author Ramos
 * @author Silva
 * @see Producto
 */
public class Perecederos extends Producto{
    private String fechaCaducidad;
    private String lote;
    
    /**
     * Constructor de la clase Perecederos.
     * 
     * @param codigo Código único del producto
     * @param nombre Nombre del producto
     * @param precio Precio del producto
     * @param cantidad Cantidad del Producto
     * @param fechaCaducidad Fecha de caducidad del Producto
     * @param lote Lote del Producto
     * @param foto Foto del Producto
     */
    public Perecederos(int codigo, String nombre, float precio, int cantidad, String fechaCaducidad, String lote, byte[]foto) {
        super(codigo, nombre, precio, cantidad, foto);
        this.fechaCaducidad = fechaCaducidad;
        this.lote = lote;
    }
    
    @Override
    public void mostrarInfo(){
        System.out.println("   Producto Perecedero:");
        System.out.println("   Nombre: " + getNombre());
        System.out.println("   Precio: $" + getPrecio());
        System.out.println("   Cantidad: " + getCantidad());
        System.out.println("   Fecha de caducidad DD.MM.AA: " + this.fechaCaducidad);
        System.out.println("   Lote: " + this.lote);
    }
    
    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }  

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }
    
}
