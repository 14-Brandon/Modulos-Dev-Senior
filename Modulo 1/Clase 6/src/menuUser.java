/*
 * Ejercicio: Aplicación de Utilidades en Consola
 * 
    Crear un programa en Java que presente un menú al usuario y realice diferentes acciones según su elección, utilizando condicionales y bucles.

    Requisitos del Programa
    El programa debe mostrar un menú de opciones al usuario en la consola. El menú debe incluir al menos las siguientes opciones:

    1. Calcular Área de una Figura (sub-opción: Círculo o Rectángulo).
    2. Calcular Edad Futura.
    3. Verificar si un Número es Primo.
    4. Salir del programa.

    El programa debe usar un bucle (while o do-while) para que el menú se muestre repetidamente después de cada operación, hasta que el usuario elija la opción "Salir".

    Se debe usar una estructura condicional (switch es ideal aquí, o if-else if) para manejar la opción que el usuario ingresa desde el menú.
    Para cada opción del menú (excepto "Salir"):

    Se debe solicitar al usuario la entrada de datos necesaria utilizando Scanner.

    Se deben realizar los cálculos o la lógica requerida utilizando variables, constantes (si aplican, como PI), y operadores.

    Se deben mostrar los resultados en la consola utilizando System.out.println() o System.out.printf() (para formato de decimales).

    Para la opción "Calcular Área de una Figura", dentro de esa sección, se debe presentar un sub-menú o solicitar al usuario
    si desea calcular el área de un círculo o un rectángulo, utilizando otra estructura condicional.

    Para la opción "Verificar si un Número es Primo", se debe implementar la lógica para determinar si un número ingresado 
    por el usuario es primo (solo divisible por 1 y por sí mismo, mayor que 1). Esto requerirá el uso de un bucle para verificar divisores.

    La opción "Salir" debe terminar la ejecución del bucle principal (usando break o modificando la condición del bucle).
    El código debe estar organizado, ser legible y estar comentado.
 */

import java.util.Scanner;

public class menuUser {
    public static void main(String[] args) {

        var entrada = new Scanner(System.in); // Defino el scanner

        int opcionMenu, opcionMenu2, repetirCase; // defino la variable contador
        var cadena = "Ingrese una opción: ";
        var cadenaProceso = "\n¿Desea realizar nuevamente el proceso? \n 1.Si \n 2.No \n";

        do {

            System.out.println("\n\n----------Menu de Usuario---------");
            System.out.println("1. Calcular el area de una figura. ");
            System.out.println("2. Calcular edad futura.");
            System.out.println("3. Verificar si un numero es primo.");
            System.out.println("4. Salir.");

            System.out.print(cadena);
            opcionMenu = entrada.nextInt();
            System.out.printf("%n");

            switch (opcionMenu) {
                case 1:
                    do {
                        System.out.println("--------------MENU Calcular el area de una figura---------");
                        System.out.println("1. Circulo.");
                        System.out.println("2. Rectangulo.");
                        System.out.print("3. Voler al menú principal.");
                        System.out.printf("%n");

                        System.out.print(cadena);
                        opcionMenu2 = entrada.nextInt();
                        System.out.printf("%n");

                        switch (opcionMenu2) {
                            case 1:
                                do {
                                    System.out.println("------CALCULAR Area Circulo----");
                                    System.out.printf("ingrese el radio del circulo: ");
                                    var radioCirculo = entrada.nextDouble();

                                    final double VALOR_PI = 3.14159;
                                    var areaCirculo = VALOR_PI * (radioCirculo * radioCirculo);

                                    System.out.printf("El area del circulo es: %.2f%n", areaCirculo);

                                    System.out.printf(cadenaProceso);
                                    System.out.printf(cadena);
                                    repetirCase = entrada.nextInt();
                                } while (repetirCase != 2);

                                break;
                            case 2:
                                do {
                                    System.out.println("------CALCULAR Area Rectangulo----");
                                    System.out.printf("ingrese la base del rectangulo: ");
                                    var baseRect = entrada.nextDouble();
                                    System.out.printf("ingrese la altura del rectangulo: ");
                                    var alturaRect = entrada.nextDouble();

                                    var areaRectangulo = baseRect * alturaRect;

                                    System.out.printf("El area del rectangulo es: %.2f%n", areaRectangulo);

                                    System.out.print(cadenaProceso);
                                    System.out.printf(cadena);
                                    repetirCase = entrada.nextInt();
                                } while (repetirCase != 2);
                                break;

                            default:
                                break;
                        }
                    } while (opcionMenu2 != 3);
                    break;
                case 2:
                do{
                    System.out.print("\nMENU Calcular edad futura.\n");
                    System.out.print("Ingrese su edad: ");
                    var edad = entrada.nextInt();
                    System.out.print("Ingrese cuántos años en el futuro desea conocer su edad: ");
                    var añosProyectados = entrada.nextInt();

                    var edadCalculada = añosProyectados + edad;

                    System.out.print(cadenaProceso);
                    System.out.printf("Su edad será de %d, dentro de %d años.%n",edadCalculada,añosProyectados);

                    System.out.print(cadenaProceso);
                    System.out.print(cadena);
                    repetirCase = entrada.nextInt();

                }while(repetirCase!=2);
                    break;
                case 3:
                do{
                    System.out.print("------MENU Verificar si un numero es primo------\n");
                    System.out.print("Ingrese un numero: ");
                    var numeroConsultar = entrada.nextInt();

                    var numeroPrimo = true;
                    if(numeroConsultar <= 0){
                        numeroPrimo = false;
                    } else {
                        for(int b = 2; b < numeroConsultar; b++){
                            if (numeroConsultar % b == 0) {
                            numeroPrimo = false;
                            
                        break;
                            }
                        }
                    }

                    if(numeroConsultar == 1 ){
                        System.out.print("El numero 1 no se considera primo ni compuesto.");
                    }  else {
                    String esPrimo = (numeroPrimo == true) ? " Es numero primo." : " No es numero primo.";
                    System.out.print("El numero " + numeroConsultar + esPrimo + "\n");
                    }

                    System.out.print(cadenaProceso);
                    System.out.print(cadena);
                    repetirCase = entrada.nextInt();
                    }while(repetirCase!=2);
                    break;

                default:
                    break;
            }

        } while (opcionMenu != 4);
        {

            System.err.printf("%n");
            System.err.printf("Usted ha seleccionado la opción %d. %n", opcionMenu);
            System.err.println("Gracias, vuelva pronto.");
        }

        entrada.close();
    }
}
