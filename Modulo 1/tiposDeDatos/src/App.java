import java.util.Scanner;

import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) throws Exception {

    // //entrada de datos por console
    // Scanner entrada = new Scanner(System.in);
    
    // //decaramos variable a recibir
    // int edad;
    // String nombre;
    // float estatura;
    // char caracter;
    
    // //SIEMPRE LIMPIAR BUFFER
    // //imprimir en consola
    // System.out.println("Digite su edad: ");
    // //la variable 'entrada' captura el string recibido para asiganarlo a la variable 'correspondiente'
    // edad = entrada.nextInt();

    // //LIMPIAR BUFFER ANTES DE RECIBIR LA INFO EN LA VARIABLE A USAR
    // entrada.nextLine();
    // System.out.println("Digite su nombre: ");
    // nombre = entrada.nextLine();

    // System.out.println("Digite su altura: ");
    // estatura = entrada.nextFloat();

    // System.out.println("Digite una letra: ");
    // caracter = entrada.next().charAt(0);

    // //Declarar variable con información literal
    // //comentar ejemplo para tomar datos por consola
    // // byte edad = 127;  // -128 - 127
    // // float altura = 1.67f; //Se debe poner la letra f para indicar que es float
    // // double salario = 4.00; //No lleva la f
    
    // //Imprimir datos por consola
    // System.out.println("Su edad es: " + edad + ".");
    // System.out.println("Su nombre es: " + nombre + ".");
    // System.out.println("Su altura es: " + estatura + ".");
    // System.out.println("Su letra es: " + caracter + ".");

    //entrada por ventana emergente
    String nombre = JOptionPane.showInputDialog("Digite el nombre:");
    int edad = Integer.parseInt(JOptionPane.showInputDialog("Digite la edad:"));
    float altura = Float.parseFloat(JOptionPane.showInputDialog("Digite la altura:"));
    double sueldo = Double.parseDouble(JOptionPane.showInputDialog("Digite el suedo:"));
    char letra = JOptionPane.showInputDialog("Digite un caracter:").charAt(0);

    //Mostrar en pantalla
    JOptionPane.showMessageDialog(null, "El nombre es:" + nombre);
    JOptionPane.showMessageDialog(null, "La edad es:" + edad);
    JOptionPane.showMessageDialog(null, "La altura es:" + altura);
    JOptionPane.showMessageDialog(null, "El sueldo es:" + sueldo);bbbbb
    JOptionPane.showMessageDialog(null, "La letra es:" + letra);



    }
}
