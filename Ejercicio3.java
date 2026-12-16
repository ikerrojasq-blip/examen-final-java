import java.util.Locale;
import java.util.Scanner;

public class EstadisticaSalon {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        
        System.out.print("Cantidad de estudiantes: ");
        int n = scanner.nextInt();
        
        if (n <= 0) {
            System.out.println("Error: La cantidad de estudiantes debe ser mayor que 0.");
        } else {
            double sumaNotas = 0.0;
            double mayor = 0.0;
            double menor = 0.0;
            int aprobados = 0;
            String lineaNotas = "";
            
            for (int i = 1; i <= n; i++) {
                System.out.print("Ingrese nota del estudiante " + i + " (0 a 20): ");
                double nota = scanner.nextDouble();
                
                if (nota < 0.0 || nota > 20.0) {
                    System.out.println("Advertencia: Nota fuera del rango vigesimal (0 a 20).");
                }
                
                if (i == 1) {
                    mayor = nota;
                    menor = nota;
                } else {
                    if (nota > mayor) {
                        mayor = nota;
                    }
                    if (nota < menor) {
                        menor = nota;
                    }
                }
                
                if (nota >= 10.5) {
                    aprobados++;
                }
                
                sumaNotas += nota;
                
                String parte = String.format(Locale.US, "Nota estudiante %d: %.1f", i, nota);
                lineaNotas += (i == 1) ? parte : " | " + parte;
            }
            
            double promedio = sumaNotas / n;
            double porcentajeAprobados = (aprobados * 100.0) / n;
            
            System.out.println(lineaNotas);
            System.out.printf(Locale.US, "Promedio: %.2f | Mayor: %.2f | Menor: %.2f | Aprobados: %.1f%%%n",
                    promedio, mayor, menor, porcentajeAprobados);
        }
        
        scanner.close();
    }
}
