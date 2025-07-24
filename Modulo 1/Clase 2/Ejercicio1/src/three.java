import javax.swing.JOptionPane;

public class three {
    public static void main(String[] args){
    
        /*
         * Melissa tiene n pesos
         * Xiomi tiene la mitad de Melissa
         * María tiene la mitad de melissa y xiomara juntas
         * Hacer un programa que calcule la cantidad de dinero que tienen las tres en total
         */

    Double n = Double.parseDouble(JOptionPane.showInputDialog("Melissa, ingrese su cantidad de dinero: "));
    
    Double nX, nM, nTotal;
    
    nX = n/2;

    nM = (n + nX)/2;
    
    nTotal = n + nX +nM; 

    JOptionPane.showMessageDialog(null,"La cantidad de Melissa es de : " + n);
    JOptionPane.showMessageDialog(null, "La cantidad de Xiomara es de : " + nX);
    JOptionPane.showMessageDialog(null, "La cantidad de María es de : " + nM);
    JOptionPane.showMessageDialog(null, "La cantidad de las 3 es de : " + nTotal);

    // System.out.println("La cantidad de Xiomara es de : " + nX);
    // System.out.println("La cantidad de María es de : " + nM);
    // System.out.println("La cantidad de las 3 es de : " + nTotal);



    }
}
