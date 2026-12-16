import java.util.Scanner;

public class AnalizadorDivisores {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese un número entero (> 1): ");
        int n = scanner.nextInt();
        
        if (n <= 1) {
            System.out.println("Error: El número debe ser mayor que 1.");
        } else {
            int contadorDivisores = 0;
            String listaDivisores = "";
            
            for (int i = 1; i <= n; i++) {
                if (n % i == 0) {
                    contadorDivisores++;
                    // Concatenamos evitando un espacio extra al inicio
                    if (listaDivisores.isEmpty()) {
                        listaDivisores += i;
                    } else {
                        listaDivisores += " " + i;
                    }
                }
            }
            
            String clasificacion = (contadorDivisores == 2) ? "Número primo" : "Número compuesto";
            
            System.out.println("Divisores de " + n + ": " + listaDivisores);
            System.out.println("Total de divisores: " + contadorDivisores + " | Clasificación: " + clasificacion);
        }
        
        scanner.close();
    }
}
