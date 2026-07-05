/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l.solid;

import java.util.ArrayList;
import java.util.Scanner;
public class LSolid {
    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);
        ArrayList<Vehiculo> cochera = new ArrayList<>();
        
        System.out.println("=== PRINCIPIO DE SUSTITUCION DE LISKOV ===");
        System.out.print("Ingrese la marca de un Auto: ");
        String marcaAuto = sc.nextLine();
        cochera.add(new Auto(marcaAuto));
        
        System.out.print("Ingrese la marca de una Bicicleta: ");
        String marcaBici = sc.nextLine();
        cochera.add(new Bicicleta(marcaBici));
        
        System.out.println("\n--- Poniendo en marcha los vehiculos de la lista ---");
        for (Vehiculo v : cochera) {
            v.moverse();
        }
    }
        
  }
    

