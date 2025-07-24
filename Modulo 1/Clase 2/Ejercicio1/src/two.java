import java.util.Scanner;

public class two {
    public static void main(String[] args){
    
        /*
         * Para certificación de modulo 4, promedio de cuatro notas.
         * 1 nota = 0.35
         * 2 nota = 0.25
         * 3 nota = 0.45
         * calcular promedio
         * 
         */


         Scanner entrada = new Scanner(System.in);

         //Declarar variables
         Double nota1, nota2, nota3;

         System.out.println("Digitar Nota 1: ");
         nota1 = entrada.nextDouble();

         System.out.println("Digitar Nota 2: ");
         nota2 = entrada.nextDouble();

         System.out.println("Digitar Nota 3: ");
         nota3 = entrada.nextDouble();

        //implementar operaciones

        //operador sencillo
        // nota1 = nota1 *0.10;

        //operador combinado
        nota1 *= 0.35;
        nota2 *= 0.25;
        nota3 *= 0.40;

        double promedio = nota1 + nota2 + nota3;

        System.out.println("El promedio de la nota es de: " + promedio);
         








    }
}
