package org.jafethperez.system;
import org.jafethperez.model.Perro;
/**
 *
 * @author informatica
 */
public class Principal {
    public static void main(String[] args) {
        System.out.println("Hola mundo estoy en kinal");
        Perro perro1 = new Perro();
        perro1.setNombre("Chuleta");
        System.out.println("EL nombre del perro: " + perro1.getNombre());
    }
}
