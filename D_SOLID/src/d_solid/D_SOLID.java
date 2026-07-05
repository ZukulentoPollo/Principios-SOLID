/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package d_solid;

import java.util.Scanner;
public class D_SOLID {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== PRINCIPIO DE INVERSION DE DEPENDENCIAS ===");
        System.out.print("Escriba el mensaje de alerta que desea enviar: ");
        String mensajeUsuario = sc.nextLine();
        
        System.out.println("Seleccione el canal de envio:");
        System.out.println("1. Correo Electronico");
        System.out.println("2. Mensaje de WhatsApp");
        System.out.print("Opcion: ");
        int opcion = sc.nextInt();
        
        INotificacion canalElegido = null;
        if (opcion == 1) {
            canalElegido = new ServicioEmail();
        } else if (opcion == 2) {
            canalElegido = new ServicioWhatsApp();
        } else {
            System.out.println("Canal no disponible.");
            return;
        }
        
        SistemaAlertas sistema = new SistemaAlertas(canalElegido);
        System.out.println("\n--- Procesando Alerta ---");
        sistema.alertarUsuario(mensajeUsuario);
    }
    
}
