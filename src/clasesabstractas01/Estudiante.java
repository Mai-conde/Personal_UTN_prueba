/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clasesabstractas01;

/**
 *pobando si se sube este cambio
 * @author maite
 */
public class Estudiante extends PersonaUniversitaria implements AccesoCampusVirtual {

    private String carrera;

    public Estudiante(String carrera, String nombre, String dni, String email) {
        super(nombre, dni, email);
        this.carrera = carrera;
    }

    
    
    @Override
    public void realizarActividadPrincipal() {
        System.out.println(nombre + "esta cursando la carrera de " + carrera);
    }
    
    public void InscribirseMateria(String materia) {
        System.out.println(nombre + " se inscribio a la materia: " + materia);
    }

    @Override
    public void ingresarCampus() {
        
    }
}
