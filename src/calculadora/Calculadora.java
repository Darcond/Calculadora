/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadora;

/**
 *
 * @author ASUS
 */
public class Calculadora {
    
    public int sumar (int a, int b)
    {
        return a + b;
    }
   
    public boolean esPar(int numero)
    {
        return numero % 2==0;
    }
    
   public static void main(String[] args)
   {
       Calculadora calc=new Calculadora();
       System.out.println("La suma es" + calc.sumar(2,3));
       System.out.println("Es por 4:?" + calc.esPar(4));
   }// cerrar clase estática
    
}// cerrar la clase principal
