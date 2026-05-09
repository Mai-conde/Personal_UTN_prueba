/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clasesabstractas01;

/**
 *
 * @author maite
 */
public class ClasesAbstractas01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        PersonaUniversitaria pu = new Estudiante("Maite", "1234", "Unemail@gmual.com", "promacion 2");
        Object o = new Estudiante("Maite", "1234", "Unemail@gmual.com", "promacion 2");
        
        ((Estudiante) pu).realizarActividadPrincipal();
        PersonaUniversitaria pu2 = new Docente("Maite" , "5432", "Otroemail@gmaul.com", "ingenieria");
        
        
        System.out.println(pu.toString());
    }
    
}
