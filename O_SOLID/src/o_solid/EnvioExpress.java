/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package o_solid;

/**
 *
 * @author USER
 */
class EnvioExpress implements IServicioEnvio {
    @Override
    public double calcularCosto(double peso) {
        return (peso * 5.0) + 10.0; 
    }
}
