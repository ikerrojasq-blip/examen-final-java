import java.util.Scanner;

public class TrianguloHueco {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese la altura N (>= 4): ");
        int n = scanner.nextInt();
        
        if (n < 4) {
            System.out.println("Error: La altura N debe ser mayor o igual que 4.");
        } else {
            for (int fila = 1; fila <= n; fila++) {
                for (int col = 1; col <= fila; col++) {
                    // Borde izquierdo (col == 1), base inferior (fila == n) o hipotenusa (col == fila)
                    if (col == 1 || fila == n || col == fila) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }
        
        scanner.close();
    }
}
