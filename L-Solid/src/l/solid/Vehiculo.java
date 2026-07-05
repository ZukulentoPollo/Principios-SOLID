/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l.solid;

/**
 *
 * @author USER
 */
public abstract class Vehiculo {
    private String marca;
    public Vehiculo(String marca) { this.marca = marca; }
    public String getMarca() { return marca; }
    public abstract void moverse();
}
