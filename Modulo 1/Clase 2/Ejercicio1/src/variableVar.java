import javax.swing.JOptionPane;

public class variableVar {
    public static void main(String[] args){
    
    var precioOoriginal = Double.parseDouble(JOptionPane.showInputDialog("Digitar el precio del producto"));

    var descuentoPorcentaje = Double.parseDouble(JOptionPane.showInputDialog("Digite el porcentaje: "));

    var descuento = (precioOoriginal * descuentoPorcentaje)/100;
    
    var totalPrecio = precioOoriginal - descuento;

    System.out.println("El precio original es: " + precioOoriginal);
    System.out.println("El descuento es de: " + descuento);
    System.out.println("El precio Total es: " + totalPrecio);












    }
}
