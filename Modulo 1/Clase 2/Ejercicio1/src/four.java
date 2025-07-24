import java.util.Scanner;

public class four {
    public static void main(String[] args){
    
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite Número:" );
        int numero = entrada.nextInt();
        if(numero >=0){

            System.out.print("El numero " + numero + " Es positivo.");

        } else {
            System.out.print("El numero "+numero+ " es negativo.");
        }
        
    }
}
