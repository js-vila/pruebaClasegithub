
package com.mycompany.pruebaclasegithub;


public class Alumno {
    
    //Esta clase se subira a github para probar
    
    //Atributos
    private String nombre;
    private String id;
    private int edad;

    //Constructor sin parametros
    public Alumno() {
    }

    //Constructor
    public Alumno(String nombre, String id, int edad) {
        this.nombre = nombre;
        this.id = id;
        this.edad = edad;
    }
    
    //Metodos getter´s and setter´s
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    //Metodo to string
    @Override
    public String toString() {
        return "Alumno{" + "nombre=" + nombre + ", id=" + id + ", edad=" + edad + '}';
    }
    
    
    
    
}
