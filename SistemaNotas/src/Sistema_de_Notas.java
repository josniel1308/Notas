//Sistema de notas; pide tres notas de un estudiante, Calcula el promedio, Use una funcion llamada Calcular_Promedio y imprima si el estudiante aprueba (si el promedio es mayor que 70 aprueba y si es menor que 70 reprueba
import java.util.Scanner;
public class Sistema_de_Notas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese la primera nota: ");
        double nota1 = scanner.nextDouble();
        
        System.out.print("Ingrese la segunda nota: ");
        double nota2 = scanner.nextDouble();
        
        System.out.print("Ingrese la tercera nota: ");
        double nota3 = scanner.nextDouble();
        
        double promedio = Calcular_Promedio(nota1, nota2, nota3);
        
        System.out.println("El promedio es: " + promedio);
        
        if (promedio >= 70) {
            System.out.println("El estudiante aprueba.");
        } else {
            System.out.println("El estudiante reprueba.");
        }
        
        scanner.close();
    }
    
    public static double Calcular_Promedio(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3;
    }
}