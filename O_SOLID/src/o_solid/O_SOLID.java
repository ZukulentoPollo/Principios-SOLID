/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package o_solid;

import java.util.Scanner;
public class O_SOLID {
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== PRINCIPIO ABIERTO / CERRADO ===");
        System.out.print("Ingrese el peso del paquete (en kg): ");
        double peso = sc.nextDouble();

        IServicioEnvio servicioSeleccionado = null;
        int op;

    do {
        System.out.println("\nSeleccione el tipo de envio:");
        System.out.println("1. Envio Estandar ($2.50 por kg)");
        System.out.println("2. Envio Express ($5.00 por kg + $10 base)");
        System.out.print("Opcion: ");
        op = sc.nextInt();

       switch (op) {
        case 1:
            servicioSeleccionado = new EnvioEstandar();
            break;

        case 2:
            servicioSeleccionado = new EnvioExpress();
            break;

        default:
            System.out.println("Opcion invalida. Intente nuevamente.");
      }

    } while (servicioSeleccionado == null);

        double costoTotal = servicioSeleccionado.calcularCosto(peso);
        System.out.println(" El costo total del envio es: $" + costoTotal);
    
  }
    
}
