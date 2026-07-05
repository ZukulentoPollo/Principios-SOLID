/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l.solid;

/**
 *
 * @author USER
 */
class Auto extends Vehiculo {
    public Auto(String marca) { super(marca); }
    @Override
    public void moverse() {
        System.out.println("El auto " + getMarca() + " ruge el motor y acelera por la carretera.");
    } 
}
