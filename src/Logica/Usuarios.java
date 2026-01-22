/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import java.awt.Image;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import javax.swing.ImageIcon;
import javax.swing.table.DefaultTableModel;

/**
 * Clase que representa un Usuario.
 * 
 * Contiene todos los datos del usuario y su propio ArrayList de productos
 * 
 * @author Morales
 * @author Montece
 * @author Ramos
 * @author Silva
 */
public class Usuarios implements Serializable{
    private ArrayList<Producto> lista = new ArrayList();
    private String nombreUsuario;
    private String contraseña;
    
    /**
     * Constructor de la clase Usuarios.
     * 
     * @param nombreUsuario Nombre del usuario
     * @param contraseña Contraseña del usuario
     */
    public Usuarios(String nombreUsuario, String contraseña) {
        this.nombreUsuario = nombreUsuario;
        this.contraseña = contraseña;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContraseña() {
        return contraseña;
    }
    
    /**
     * Agrega un producto no perecedero a la lista de productos.
     *
     * @param prod El producto no perecedero a agregar
     */
    public void agregarProducto(NoPerecederos prod){
        lista.add(prod);  
    }
    
    /**
     * Agrega un producto perecedero a la lista de productos.
     *
     * @param prod El producto perecedero a agregar
     */
    public void agregarProducto(Perecederos prod){
        lista.add(prod);  
    }
    
    /**
     * Agrega una lista de productos a la lista existente.
     *
     * @param nuevos Lista de productos a agregar
     */
    public void agregarProductos(ArrayList<Producto> nuevos) {
        for (Producto p : nuevos) {
            lista.add(p);
        }
    }
    
    /**
     * Devuelve una copia de la lista actual de productos.
     *
     * @return Una nueva lista que contiene todos los productos registrados
     */
    public ArrayList<Producto> listar(){
        return new ArrayList<>(lista);  
    }
    
    /**
     * Elimina un producto de la lista según su código.
     *
     * Recorre la lista de productos y elimina el primero que coincida con el código proporcionado.
     *
     * @param codigo Código del producto a eliminar
     */
    public void eliminarProducto(int codigo) {
        Iterator<Producto> it = lista.iterator();
        while (it.hasNext()) {
            Producto e = it.next();
            if (e.getCodigo() == codigo) {
                it.remove(); 
                break; 
            }
        }
    }
    
    /**
     * Llena un modelo de tabla con los datos de los productos de la lista.
     * @param dtm El modelo de tabla a actualizar
     * @return El modelo de tabla con los productos agregados
     */
    public DefaultTableModel actualizarLista(DefaultTableModel dtm){
        for (Producto e : lista) {
            Object icono = "N/A";
            try {
                byte [] img = e.getFoto();
                if (img != null) {
                    ImageIcon original = Metodos.bytesAImagen(img);
                    if (original != null && original.getImage() != null) {
                        Image imgEscalada = original.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                        icono = new ImageIcon(imgEscalada);
                    }
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
            
            if(e instanceof Perecederos){
                Perecederos p = (Perecederos) e;
                dtm.addRow(new Object[]{
                    "Perecedero",
                    p.getCodigo(),
                    p.getNombre(),
                    p.getPrecio(),
                    p.getCantidad(),
                    p.getFechaCaducidad(),
                    p.getLote(),
                    "N/A",
                    icono
                    });
            }
            if(e instanceof NoPerecederos){
                NoPerecederos p = (NoPerecederos) e;
                dtm.addRow(new Object[]{
                    "No Perecedero",
                    p.getCodigo(),
                    p.getNombre(),
                    p.getPrecio(),
                    p.getCantidad(),
                    "N/A",
                    "N/A",
                    p.getFabricante(),
                    icono
                });
            }
        }
        return dtm;
    }
    
    /**
     * Obtiene la cantidad total de productos registrados en la lista.
     *
     * @return Número total de productos
     */
    public int getCantidadProductos() {
       return lista.size();
    }
    
    /**
     * Busca un producto en la lista por su código.
     *
     * Recorre todos los productos almacenados y devuelve el primero que coincida con el código proporcionado.
     *
     * @param codigo Código del producto a buscar
     * @return El producto encontrado, o {@code null} si no existe
     */    
    public Producto buscarPorCodigo(int codigo){
        for(Producto e: lista){
            if(e.getCodigo() == codigo){
                return e;
            }
        }
        return null;
    }
       
}
