import javax.swing.JOptionPane;

public class one {
    public static void main(String[] args){
    
    double precioOoriginal = Double.parseDouble(JOptionPane.showInputDialog("Digitar el precio del producto"));

    double descuentoPorcentaje = Double.parseDouble(JOptionPane.showInputDialog("Digite el porcentaje: "));

    double descuento = (precioOoriginal * descuentoPorcentaje)/100;
    
    double totalPrecio = precioOoriginal - descuento;

    System.out.println("El precio original es: " + precioOoriginal);
    System.out.println("El descuento es de: " + descuento);
    System.out.println("El precio Total es: " + totalPrecio);












    }
}
