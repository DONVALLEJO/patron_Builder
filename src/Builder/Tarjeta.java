/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Builder;

/**
 *
 * @author DON M1O DEV
 */
public class Tarjeta {
    private final String Tipo_tarjeta;
    private final String numero;
    private final String nombre;
    private final int expira;
    private final boolean creditos;
    
    private Tarjeta(TarjetaBuilder builder){  
        this.Tipo_tarjeta = builder.Tipo_tarjeta;
        this.numero = builder.numero;
        this.nombre = builder.nombre;
        this.expira = builder.expira;
        this.creditos = builder.creditos;
    }

    public String getTipo_tarjeta() {
        return Tipo_tarjeta;
    }

    public String getNumero() {
        return numero;
    }

    public String getNombre() {
        return nombre;
    }

    public int getExpira() {
        return expira;
    }

    public boolean isCreditos() {
        return creditos;
    }

    @Override
    public String toString() {
        return 
                "Tarjeta{\n" 
                + "Tipo_tarjeta = " + Tipo_tarjeta 
                + "\n numero = " + numero + ","
                + "\n nombre = " + nombre 
                + ",\n expira = " + expira 
                + ", \n creditos = " + creditos + "\n"+ 
                '}';
    }
    
    
    
    
    
    
    public static class TarjetaBuilder{
        // los mismos atributos de la clase tarjeta
        
    private  String Tipo_tarjeta;
    private  String numero;
    private  String nombre;
    private  int expira;
    private  boolean creditos;
    
    // estos parametros son obligatorios
    public  TarjetaBuilder(String tipo_tarjeta, String numero){
        this.Tipo_tarjeta = tipo_tarjeta;
        this.numero = numero;
    }
    
    public  TarjetaBuilder nombre(String nombre){
        this.nombre = nombre;
        return this;
       }
     public  TarjetaBuilder expira(int expira){
        this.expira = expira;
        return this;
       }
      public  TarjetaBuilder creditos(boolean creditos){
        this.creditos = creditos;
        return this;
       }
      
      
      // llamamos la clase padre con el metodo build para que nos devuelva una nueva tarjeta
       public  Tarjeta build(){        
        return new Tarjeta(this);
       }
    
    }
}
