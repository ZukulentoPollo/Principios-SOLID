/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package d_solid;

/**
 *
 * @author USER
 */
public class ServicioEmail implements INotificacion {
    @Override
    public void enviar(String mensaje) { 
        System.out.println("[Email] Enviado con exito: " + mensaje); 
    }
}
