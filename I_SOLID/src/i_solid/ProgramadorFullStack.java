/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package i_solid;

/**
 *
 * @author USER
 */
public class ProgramadorFullStack implements IDesarrolladorBackend, IDesarrolladorFrontend {
    @Override
    public void programarLogica() { 
        System.out.println("Trabajando en Backend: Creando APIs."); 
    }
    @Override
    public void disenarInterfaz() { 
        System.out.println("Trabajando en Frontend: Disenando las pantallas con CSS."); 
    }
}
