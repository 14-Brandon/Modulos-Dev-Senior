import java.util.Scanner;

public class calculadoreaIMC {

    public static void main(String[] args) {

        var entrada = new Scanner(System.in);

        System.out.print("Ingrese su altura en cm: ");
        var altura = entrada.nextInt();

        System.out.print("Ingrese su Peso en kilogramos: ");
        var peso = entrada.nextDouble();

        var altura2 = altura  / 100.0;
        var imc = peso / (altura2 * altura2); 
        
        // altura/= 100.0;
        // var imc = peso / (altura * altura); 
        

        System.out.printf("El indice de masa corporal es %.1f%n", imc);

        entrada.close();
        
    }
    
}
