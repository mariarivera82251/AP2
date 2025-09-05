
package programacionorientadaobjetos;

public class Persona {
    private String nombre;
    int edad;
    //Constructor,inicializa nombre 
    public Persona(String nombre, int edad)
    {
        this.nombre = nombre;
        this.edad = edad;
    }

    public Persona(String nombre) {
        this.nombre = nombre;
    }
        

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    public void Saludar()
    {
        System.out.println("Hola, mi nombre es: " + nombre);
    }
    
}
