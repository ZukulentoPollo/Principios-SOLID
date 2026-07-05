/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package s.solid.e;

/**
 *
 * @author USER
 */
public class Estudiante {
    private String nombre,acignatura;
    private double nota1,nota2;

    public Estudiante() {
    }

    public Estudiante(String nombre, String acignatura, double nota1, double nota2) {
        this.nombre = nombre;
        this.acignatura = acignatura;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAcignatura() {
        return acignatura;
    }

    public void setAcignatura(String acignatura) {
        this.acignatura = acignatura;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }
    
    
}
