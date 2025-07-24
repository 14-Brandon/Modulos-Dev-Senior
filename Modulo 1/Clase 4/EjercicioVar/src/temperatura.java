import java.util.Scanner;

import javax.swing.JOptionPane;

public class temperatura {
    public static void main(String[] args) {

    /*
     * Escribir un programa que convierta una temperatura dada en gradus celsius a grados fahrenheit y kelvin.
     * Usa las siguientes formulas:
     * 
     *Fahrenheit = Celsius * 9/5 + 32
     * Kelvin = celsius + 273.15
     */
    
    var entrada = new Scanner(System.in);

    System.out.print("Ingrese los grados celcius: ");
    var celsius = entrada.nextDouble();
    var fahrenheit = celsius * (9.0 / 5) + 32;
    
    var kelvin = celsius + 273.15;
    
    System.out.printf("Los grados celsius son %.2f, %n Los grados celsius en Fahrenheit son %.5f, %n Los grados celsius en kelvin son %.2f",   celsius, fahrenheit, kelvin);
    // JOptionPane.showMessageDialog(null,"Los grados celsius son "+celsius);
    // JOptionPane.showMessageDialog(null,"Los grados celsius en fFahrenheit son "+fahrenheit);
    // JOptionPane.showMessageDialog(null,"Los grados celsius son "+kelvin);
    
    entrada.close();



    }
}
