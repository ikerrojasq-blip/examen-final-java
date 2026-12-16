import java.util.Locale;
import java.util.Scanner;

public class CajaRegistradora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        double subtotal = 0.0;

        System.out.print("Precio producto (0 para salir): ");
        double precio = scanner.nextDouble();

        while (precio != 0) {
            if (precio < 0) {
                System.out.println("Error: El precio no puede ser negativo.");
            } else {
                System.out.print("Cantidad: ");
                int cantidad = scanner.nextInt();

                if (cantidad <= 0) {
                    System.out.println("Error: La cantidad debe ser mayor que 0.");
                } else {
                    subtotal += precio * cantidad;
                }
            }

            System.out.print("Precio producto (0 para salir): ");
            precio = scanner.nextDouble();
        }

        double descuento = (subtotal > 200.00) ? subtotal * 0.10 : 0.0;
        double totalPagar = subtotal - descuento;

        System.out.printf(Locale.US, "Subtotal: S/ %.2f | Descuento (10%%): S/ %.2f | Total a pagar: S/ %.2f%n",
                subtotal, descuento, totalPagar);

        scanner.close();
    }
}
