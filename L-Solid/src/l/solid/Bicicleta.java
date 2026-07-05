/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l.solid;

/**
 *
 * @author USER
 */
public class Bicicleta extends Vehiculo {
    public Bicicleta(String marca) { super(marca); }
    @Override
    public void moverse() {
        System.out.println("La bicicleta " + getMarca() + " avanza silenciosamente pedaleando.");
    }
}
