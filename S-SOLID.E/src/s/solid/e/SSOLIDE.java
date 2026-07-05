/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package s.solid.e;

import java.util.ArrayList;
import java.util.Scanner;
public class SSOLIDE {
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc= new Scanner(System.in);
        Estudiante estu =new Estudiante();
        int op;
        
        GenerarLista lista = new GenerarLista();
        ArrayList<Estudiante> es= new ArrayList<>();
        do{
            System.out.println("==Reguistro Estudiantil===");
            System.out.println("1. Reguistrar Estudiante");
            System.out.println("2. Mostrar Estudiante");
            System.out.println("3. Generar PDF");
            System.out.println("4. Salir");
            System.out.println("Ingrese una pocion");
            op=sc.nextInt();
            sc.nextLine();
            switch(op){
                case 1:
                    estu= new Estudiante();
                    System.out.println("Ingrese el Nombre del Estudainte");
                    estu.setNombre(sc.nextLine());
                    System.out.println("Ingrese la Asignatura");
                    estu.setAcignatura(sc.nextLine());
                    System.out.println("Ingrese la nota 1");
                    estu.setNota1(sc.nextDouble());
                    sc.nextLine();
                    es.add(estu);
                    System.out.println("Ingrese la nota 2");
                    estu.setNota2(sc.nextDouble());
                    sc.nextLine();
                    break;
                case 2:
                    for(Estudiante e: es){
                        lista.mostrarEmpleado(e);
                    }break;
                case 3:
                    lista.generarPDF(es);break;
                case 4:
                    break;         
            }
        }while(op!=4);  
    }  
}
