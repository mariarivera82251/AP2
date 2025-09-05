
package programacionorientadaobjetos;

public class Estudiante extends Persona{
 int codigoEstudiante;
 
 public Estudiante(String nombre,int edad,int codigoEstudiante)
 {
   super(nombre,edad);
   this.codigoEstudiante = codigoEstudiante;
 }   
 
 public int getcodigoEstudiante(){
     return codigoEstudiante;
 }
 
 public void setCodigoEstudiante(int codigoEstudiante) {
     this.codigoEstudiante = codigoEstudiante; 
 }
 
 public void mostrarDatos()
 {
     System.out.println("Hola mi nombre es: " + getNombre() + "mi edad es: " + edad + " y mi código de estudiante es: " + codigoEstudiante);
 }
}
