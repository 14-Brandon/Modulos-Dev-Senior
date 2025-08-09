import java.util.Scanner;

public class operadorTernario {
    public static void main(String[] args) throws Exception {

        var entrada = new Scanner(System.in);
        double  num1;

        System.out.println("Ingrese un entero: ");
        num1 = entrada.nextDouble();

        String resul = (num1 % 2 == 0) ? "Es primo":"NO es primo";

        System.out.printf("El numero %.0f,  %s",num1,resul);

    }
}
