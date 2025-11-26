import java.util.Scanner;

public class Facturacion {
    public static void main(String[] args) {

        String nombreProducto;
        double precioProducto;
        int cantidadComprar;
        final double impuesto = (double) 0.21;
        double dineroCliente;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrece el Nombre del Producto");
        nombreProducto = scanner.nextLine();

        System.out.println("Ingrece el Precio del Producto");
        precioProducto = scanner.nextDouble();

        System.out.println("Ingrece la Cantidad del Producto");
        cantidadComprar = scanner.nextInt();

        System.out.println("Ingrece Cuanto Dinero traes");
        dineroCliente = scanner.nextDouble();

        double subTotal = precioProducto * cantidadComprar;

        double calcularTotalPagar = subTotal + (subTotal * impuesto);

        int totalRedondeado = (int)calcularTotalPagar;

        //Validacion

        boolean puedeComprar = (dineroCliente >= totalRedondeado);

        System.out.println("Nombre del prodcuto: "+ nombreProducto);
        System.out.println("Precio: "+ precioProducto);
        System.out.println("Cantidad: "+ cantidadComprar);
        System.out.println("Compra aprobada:" + puedeComprar);


        }
    }
