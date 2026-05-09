/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clasesabstractas01;

/**
 *
 * @author maite
 */
public class Docente extends PersonaUniversitaria  {
    private String departamento;

    public Docente(String departamento, String nombre, String dni, String email) {
        super(nombre, dni, email);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println(nombre + " pertene al departamento " + departamento);
    }
    

   
    
}
