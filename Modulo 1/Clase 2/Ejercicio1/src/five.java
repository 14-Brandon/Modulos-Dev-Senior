import java.util.Scanner;

public class five {
        public static void main(String[] args){

        /*
         * El gobierno lanza proyecto e ayudas economicas para la poblacion dependiendo de sui estrato
         * Estrato 0 = 5M
         * Estrato 1 = 3.5M
         * Estrato 2 = 2.5M
         * Estrato 3 = 1M
         * Estrato 4 = 0
         * Estrato 5 = -2.5M
         * Estrato 6 = -5M
         * > estrato 6 = error
         * < 0 = error
         * 
         * este dinero es destinado a compras de vivienda
         */

        
        Scanner entrada = new Scanner(System.in);

        int estrato;
        double vInmueble, valorTotalInmueble, descuento, impuesto;

        System.out.print("Digite su estrato: ");
        estrato = entrada.nextInt();

        System.out.print("Digite el valor del inmueble: ");
        vInmueble = entrada.nextDouble();

        if(estrato == 0){
            descuento = 5000000;
            valorTotalInmueble = vInmueble - descuento;
            System.out.println("Tiene subsidio de 5M");
            System.out.print("La vivienda costará " + valorTotalInmueble + ". \n El descuento aplicado es: " + descuento);
        } else if(estrato == 1){ 

            descuento = 2500000;
            valorTotalInmueble = vInmueble - descuento;
            System.out.println("Tiene subsidio de 3.5M");
            System.out.print("La vivienda costará " + valorTotalInmueble + ". \n El descuento aplicado es: " + descuento);
        } else if(estrato == 2){ 

            descuento = 3500000;
            valorTotalInmueble = vInmueble - descuento;
            System.out.println("Tiene subsidio de 2.5M");
            System.out.print("La vivienda costará " + valorTotalInmueble + ". \n El descuento aplicado es: " + descuento);
        } else if(estrato == 3){ 

            descuento = 1000000;
            valorTotalInmueble = vInmueble - descuento;
            System.out.println("Tiene subsidio de 1M");
            System.out.print("La vivienda costará " + valorTotalInmueble + ". \n El descuento aplicado es: " + descuento);
        } else if(estrato == 4){ 

            descuento = 0;
            valorTotalInmueble = vInmueble - descuento;
            System.out.println("no Tiene subsidio.");
            System.out.print("La vivienda costará " + valorTotalInmueble + ". \n El descuento aplicado es: " + descuento);
        } else if(estrato == 5){ 

            impuesto = 2500000;
            valorTotalInmueble = vInmueble + impuesto;
            System.out.println("Tiene impuesto de 2.5M");
            System.out.print("La vivienda costará " + valorTotalInmueble + ". \n El impuesto aplicado es: " + impuesto);
        } else if(estrato == 6){ 

            impuesto = 5000000;
            valorTotalInmueble = vInmueble + impuesto;
            System.out.println("Tiene impuesto de 5M");
            System.out.print("La vivienda costará " + valorTotalInmueble + ". \n El impuesto aplicado es: " + impuesto);
        } else{
            System.out.println("ERROR, EL ESTRATO" + estrato +" es INVALIDo");
        } 














    }
}

