/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package d_solid;

/**
 *
 * @author USER
 */
public class SistemaAlertas {
    private INotificacion canal;

    public SistemaAlertas(INotificacion canal) { 
        this.canal = canal; 
    }

    public void alertarUsuario(String texto) { 
        canal.enviar(texto); 
    }
}
