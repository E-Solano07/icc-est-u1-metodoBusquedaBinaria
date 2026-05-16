import java.util.Scanner;
import controllers.BusquedaBinaria;
import models.Persona;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner entrada = new Scanner(System.in);
        
        Persona[] personas = new Persona[9];

        personas[0] = new Persona("Juan", 4);
        personas[1] = new Persona("Maria", 5);
        personas[2] = new Persona("Pablo", 18);
        personas[3] = new Persona("David", 60);
        personas[4] = new Persona("Mateo", 25);
        personas[5] = new Persona("Diego", 12);
        personas[6] = new Persona("Ana", 8);
        personas[7] = new Persona("Alicia", 9);
        personas[8] = new Persona("Jaime", 40);

        System.out.print("Ingrese la edad de la persona: ");
        int edadBuscar = entrada.nextInt();

        BusquedaBinaria busqueda = new BusquedaBinaria();

        Persona personaEncontrada = busqueda.findPersonByAge(personas, edadBuscar);

        if (personaEncontrada != null) {
            System.out.println("La persona con la edad " + edadBuscar + " es " + personaEncontrada.getNombre());
        }else {
            System.out.println("No existe persona con esa edad");
        }

        entrada.close();
    }
}