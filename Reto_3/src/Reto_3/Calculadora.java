package Reto_3;
import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char continuar;
        System.out.println("=== CALCULADORA ===");
        do {
            System.out.println("\n--- Nueva operación ---");
            double num1 = 0, num2 = 0;
            boolean entradaValida = false;
            while (!entradaValida) {
                System.out.print("Ingrese el primer número: ");
                if (scanner.hasNextDouble()) {
                    num1 = scanner.nextDouble();
                    entradaValida = true;
                } else {
                    System.out.println("❌ Error: Debe ingresar un número válido (entero o decimal).");
                    scanner.next(); 
                }
            } 
            entradaValida = false;
            while (!entradaValida) {
                System.out.print("Ingrese el segundo número: ");
                if (scanner.hasNextDouble()) {
                    num2 = scanner.nextDouble();
                    entradaValida = true;
                } else {
                    System.out.println("❌ Error: Debe ingresar un número válido (entero o decimal).");
                    scanner.next(); 
                } 
            } 
            System.out.println("\nOperaciones disponibles:");
            System.out.println("+  : Suma");
            System.out.println("-  : Resta");
            System.out.println("*  : Multiplicación");
            System.out.println("/  : División");
            System.out.print("Seleccione la operación: ");
            char operacion = scanner.next().charAt(0);
            double resultado = 0;
            boolean operacionValida = true;
            switch (operacion) {
                case '+':
                    resultado = num1 + num2;
                    System.out.println("\n " + num1 + " + " + num2 + " = " + resultado);
                    break;
                case '-':
                    resultado = num1 - num2;
                    System.out.println("\n " + num1 + " - " + num2 + " = " + resultado);
                    break;
                case '*':
                    resultado = num1 * num2;
                    System.out.println("\n " + num1 + " * " + num2 + " = " + resultado);
                    break;
                case '/':
                    if (num2 == 0) {
                        System.out.println("\n Error: No se puede dividir entre cero.");
                        operacionValida = false;
                    } else {
                        resultado = num1 / num2;
                        System.out.println("\n " + num1 + " / " + num2 + " = " + resultado);
                    }
                    break;
                default:
                    System.out.println("\n Error: Operación no válida. Use +, -, * o /");
                    operacionValida = false;
            }
            System.out.println("\n¿Desea realizar otra operación?");
            System.out.print("Presione 'S' para continuar o cualquier otra tecla para salir: ");
            continuar = scanner.next().toUpperCase().charAt(0);
        } while (continuar == 'S');
        System.out.println("\n ¡Gracias por usar la calculadora! Hasta luego.");
        scanner.close();
    } 
} 