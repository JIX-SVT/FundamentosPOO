package org.jafethperez.model;

/**
 *
 * @author informatica
 */
public class Perro extends Animal{
    private boolean entrenado;
    
    public void traerPelota(){
        System.out.println("El perro "+super.getNombre()+ " Trae la pelota");
    }
    
    
    
    public boolean gtEntrenado(){
        return this.entrenado;
        
    }
    public void setEntrendao(boolean entrenado){
        this.entrenado =entrenado;
    }
}
