package Logica;

/**
 * Clase que representa un producto no perecedero.
 * @author Morales
 * @author Montece
 * @author Ramos
 * @author Silva
 * @see Producto
 */
public class NoPerecederos extends Producto{
    private String fabricante;
    
    /**
     * Constructor de la clase NoPerecederos.
     * 
     * @param codigo Código único del producto
     * @param nombre Nombre del producto
     * @param precio Precio del producto
     * @param cantidad Cantidad del Producto
     * @param fabricante Frabricante del Producto
     * @param foto Foto del Producto
     */
    public NoPerecederos(int codigo, String nombre, float precio, int cantidad, String fabricante, byte[] foto) {
        super(codigo, nombre, precio, cantidad, foto);
        this.fabricante = fabricante;
    }
    
    @Override
    public void mostrarInfo(){
        System.out.println("   Producto No Perecedero:");
        System.out.println("   Nombre: " + getNombre());
        System.out.println("   Precio: $" + getPrecio());
        System.out.println("   Cantidad: " + getCantidad());
        System.out.println("   Fabricante: " + this.fabricante);
    }
    
    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }
    
}
