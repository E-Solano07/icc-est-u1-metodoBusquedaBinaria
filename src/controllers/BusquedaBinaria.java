package controllers;

import models.Persona;

public class BusquedaBinaria {

    public Persona findPersonByAge(Persona[] personas, int edadBuscar) {
        sortPersonasByAge(personas);

        int bajo = 0;
        int alto = personas.length - 1;

        while (bajo <= alto) {

            mostrarRango(personas, bajo, alto);

            int centro = (bajo + alto) / 2;
            int valorCentro = personas[centro].getEdad();

            System.out.print(
                "bajo= " + bajo + 
                " alto= " + alto +
                " centro= " + centro +
                " valorCentro= " + valorCentro
            );

            if (valorCentro == edadBuscar) {
                System.out.println(" --> ENCONTRADA");
                System.out.println();

                while (centro > 0 && personas[centro - 1].getEdad() == edadBuscar) {
                    centro--;
                }

                return personas[centro];
            }

            if (valorCentro > edadBuscar) {
                System.out.println(" --> IZQUIERDA");
                System.out.println();
                alto = centro - 1;
            }else {
                System.out.println(" --> DERECHA");
                System.out.println();
                bajo = centro + 1;
            }
        }

        return null;
    }

    private void sortPersonasByAge(Persona[] personas) {

        for (int i = 0; i < personas.length - 1; i++) {
            boolean swap = false;

            for (int j = 0; j < personas.length - 1 - i; j++) {
                if (personas[j].getEdad() > personas[j + 1].getEdad()) {
                    Persona aux = personas[j];
                    personas[j] = personas [j + 1];
                    personas[j + 1] = aux;
                    swap = true;
                }
            }
            if (!swap) {
                break;
            }
        }
    }
    
    private void mostrarRango(Persona[] personas, int bajo, int alto) {

        for(int i = bajo; i <= alto; i++) {
            System.out.print(personas[i].getEdad());

            if (i < alto) {
                System.out.print(" | ");
            }
        }

        System.out.println();
    }
}   