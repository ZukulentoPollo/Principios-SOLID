/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package o_solid;

/**
 *
 * @author USER
 */
public class CalculadoraEnvios {
    public void procesarEnvio(IServicioEnvio servicio, double peso) {
        double costo = servicio.calcularCosto(peso);
        System.out.println("El costo total del envio es: $" + costo);
    }
}

