/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package i_solid;

import java.util.Scanner;

/**
 *
 * @author USER
 */
public class I_SOLID {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("=== PRINCIPIO DE SEGREGACION DE INTERFACES ===");
       int opcion;
       do {
           System.out.println("Que tipo de desarrollador desea evaluar?");
           System.out.println("1. Desarrollador Backend Puro (Java)");
           System.out.println("2. Desarrollador FullStack");
           System.out.print("Opcion: ");
           opcion = sc.nextInt();

          System.out.println("\n--- Asignando tareas del perfil ---");

        switch (opcion) {
             case 1:
             IDesarrolladorBackend devBackend = new ProgramadorJava();
             devBackend.programarLogica();
             break;

            case 2:
            ProgramadorFullStack devFull = new ProgramadorFullStack();
            devFull.programarLogica();
            devFull.disenarInterfaz();
            break;

           default:
           System.out.println("Opcion no valida. Intente nuevamente.\n");
        }

      } while (opcion != 1 && opcion != 2);

          sc.close();
    }
}

