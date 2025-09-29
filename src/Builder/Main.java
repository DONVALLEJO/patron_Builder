package Builder;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;




/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DON M1O DEV
 */
public class Main {
   
    public static void main(String[] args) {
        
         for (int i = 0; i < 1; i++) {
            probarBuilder();
            probarBuilder2();
        }
       
    }
    
    private static void probarBuilder(){
      /* Tarjeta tar = new Tarjeta(
                "VISA","000 1111 2222 3333")
                */
    String tipo_tarj = JOptionPane.showInputDialog(null,
"Ingrese el tipo de Tarjeta", "Datos de la tarjeta",
JOptionPane.QUESTION_MESSAGE);
    
        String num_tarj = JOptionPane.showInputDialog(null,
"Ingrese el numero de Tarjeta", "Datos de la tarjeta",
JOptionPane.QUESTION_MESSAGE);
        
      
               String nom = JOptionPane.showInputDialog(null,
"Ingrese el nombre del propietario", "Datos del propietario",
JOptionPane.QUESTION_MESSAGE);
               
                      String exp = JOptionPane.showInputDialog(null,
"VENCIMIENTO", "año de  expiracion",
JOptionPane.QUESTION_MESSAGE);
                      int number = Integer.parseInt(exp);
                      
                      
                Object seleccion = JOptionPane.showInputDialog(null,
"activa o inactiva", "valida o no",
JOptionPane.QUESTION_MESSAGE,null, new Object[]
{"true","false"},"true");
                      
                     
                     
        
      Tarjeta tar = new Tarjeta.TarjetaBuilder(tipo_tarj,num_tarj)
              .nombre(nom)
              .expira(number)
              .creditos(true)
              .build();
      
        System.out.println("IMPRIMIENDO TARJETA");
        JOptionPane.showMessageDialog(null, tar, "INFORMACION DE LA TARJETA",1);
        
                     
      
    }
    
    
    
    private static void probarBuilder2(){
      /* Tarjeta tar = new Tarjeta(
                "VISA","000 1111 2222 3333")
                */
    String tipo_tarj = JOptionPane.showInputDialog(null,
"Ingrese el tipo de Tarjeta", "Datos de la tarjeta",
JOptionPane.QUESTION_MESSAGE);
    
        String num_tarj = JOptionPane.showInputDialog(null,
"Ingrese el numero de Tarjeta", "Datos de la tarjeta",
JOptionPane.QUESTION_MESSAGE);
        
      
               String nom = JOptionPane.showInputDialog(null,
"Ingrese el nombre del propietario", "Datos del propietario",
JOptionPane.QUESTION_MESSAGE);
               
  
                      
                     
                     
        
      Tarjeta tar = new Tarjeta.TarjetaBuilder(tipo_tarj,num_tarj)
              .nombre(nom)
              
              .build();
      
        System.out.println("IMPRIMIENDO TARJETA");
        JOptionPane.showMessageDialog(null, tar, "INFORMACION DE LA TARJETA",1);
        
        
        
        
        
              
      
    }
}
