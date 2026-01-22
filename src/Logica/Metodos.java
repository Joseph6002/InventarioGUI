package Logica;


import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 * Clase que contiene metodos generales.
 * @author Morales
 * @author Montece
 * @author Ramos
 * @author Silva
 */
public class Metodos {
    private static final String ARCHIVO = "usuarios.dat";
    
    /**
     * Metodo para elegir entre un Perecedero y un NoPerecedero.
     * 
     * @return Un número entero: 0 si se elige "Perecedero", 1 si se elige "No Perecedero".
     * 
     */
    public int eleccion(){
        String[] opciones = {"Perecedero", "No Perecedero" };

        int opcion = JOptionPane.showOptionDialog(
            null,                                  
            "Tipo de producto",  
            "Elección",                        
            JOptionPane.DEFAULT_OPTION,            
            JOptionPane.QUESTION_MESSAGE,          
            null,                                  
            opciones,                              
            opciones[0]                            
            );        
        return opcion;
    }
    
    /**
     * Metodo para confirmar la salida de un formulario.
     * 
     * @return Un número entero: 0 si se elige "Yes", 1 si se elige "No".
     * 
     */
    public static int confirmacion(){
        int opcion = JOptionPane.showConfirmDialog(
            null,                               
            "¿Estás seguro de que deseas salir?", 
            "Confirmación",                      
            JOptionPane.YES_NO_OPTION,          
            JOptionPane.QUESTION_MESSAGE        
            );
        return opcion;
    }
    
    /**
     * Metodo para validar ingreso de numeros.
     * 
     * @param evt El evento que se generó al ingresar datos
     * @param maxDigitos La cantidad de digitos maximos que se pueden ingresar
     * @param permitirDecimal Verifica si se puede utilizar decimal o no
     * 
     */
    public void validarIngresoNumeros(java.awt.event.KeyEvent evt, int maxDigitos, boolean permitirDecimal){
        char c = evt.getKeyChar();
        JTextField txt = (JTextField)evt.getComponent(); 
        String texto = txt.getText();
        
        if (permitirDecimal && c == '.') {
            if (texto.contains(".")) {
                evt.consume(); 
            }
            return; 
        }
        
        if (Character.isDigit(c)) {
            if (texto.length() >= maxDigitos) {
                evt.consume(); 
            }
            return;
        }
        evt.consume();
    }
    
    /**
     * Metodo para validar ingreso de letras.
     * 
     * @param evt El evento que se generó al ingresar datos
     * @param maxCaracteres La cantidad de letras maximas que se pueden ingresar
     * 
     */
    public void validarIngresoLetras(java.awt.event.KeyEvent evt, int maxCaracteres){
        char c = evt.getKeyChar();
        if (!Character.isLetter(c) && c!=' '){    
            evt.consume();
        } else{
            JTextField txt = (JTextField)evt.getComponent(); 
            int lon = txt.getText().length();
            if(lon >= maxCaracteres){
               evt.consume();
            } else{
                c = Character.toUpperCase(c);
                evt.setKeyChar(c);
            }
        }
    }
    
    /**
     * Metodo para serializar la lista de usuarios.
     * 
     * @param listaUsuarios ArrayList que contiene todos los usuarios
     * 
     */
    public static void Serializar(ArrayList<Usuarios> listaUsuarios) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            oos.writeObject(listaUsuarios);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Metodo para seserializar la lista de usuarios.
     * 
     * @return ArrayList de usuarios
     * 
     */
    public static ArrayList<Usuarios> Deserializar() {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            return new ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO))) {
            return (ArrayList<Usuarios>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    /**
     * Metodo para convertir la imagen a bytes.
     * 
     * @param archivo Archivo de una imagen a convertir
     * @return Un arreglo de bytes que representa la imagen
     * @throws IOException Si ocurre un error al leer el archivo o al escribir la imagen
     * 
     */
    public static byte[] imagenABytes(File archivo) throws IOException {
        BufferedImage img = ImageIO.read(archivo);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(img, "jpg", baos); 
        return baos.toByteArray();
    }
    
    /**
     * Convierte un arreglo de bytes en un objeto.
     *
     * Este método interpreta los bytes como una imagen
     *
     * @param datos Arreglo de bytes que representa una imagen
     * @return Un icono a partir de la imagen
     * @throws IOException Si los datos no corresponden a una imagen válida o hay un error de lectura
     */
    public static ImageIcon bytesAImagen(byte[] datos) throws IOException {
        ByteArrayInputStream bais = new ByteArrayInputStream(datos);
        BufferedImage img = ImageIO.read(bais);
        
        if (img == null) {
            throw new IOException("Los datos no representan una imagen válida.");
        }
        Image imagenEscalada = img.getScaledInstance(120,120, Image.SCALE_SMOOTH);
        return new ImageIcon(imagenEscalada);
    }
    
    /**
     * Abre un cuadro de diálogo para que el usuario seleccione una imagen y la convierte a un arreglo de bytes.
     *
     * Este método utiliza un JFileChooser para permitir al usuario seleccionar un archivo de imagen 
     *
     * @return Un arreglo de bytes que representa la imagen seleccionada, o {@code null} si no se seleccionó una imagen o ocurrió un error
     */    
    public static byte[] seleccionarImagenByte() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setCurrentDirectory(new File(System.getProperty("user.home"), "Pictures"));
        fileChooser.setDialogTitle("Selecciona una imagen");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Imágenes", "jpg"));

        int resultado = fileChooser.showOpenDialog(null);

        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivoImagen = fileChooser.getSelectedFile();
            try {
                return imagenABytes(archivoImagen);
            } catch (IOException e) {
                
                JOptionPane.showMessageDialog(null, "Error al leer la imagen.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "No se seleccionó ninguna imagen.");
        }
        return null;
    }
  
}
