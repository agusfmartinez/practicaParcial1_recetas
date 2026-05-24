package ar.edu.unahur.obj2.practicaparcial1.nutricionistas;

import ar.edu.unahur.obj2.practicaparcial1.clientes.Cliente;
import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;
import ar.edu.unahur.obj2.practicaparcial1.recetas.Receta;

import java.util.ArrayList;
import java.util.List;

public class Nutricionista {
    private static Nutricionista instance = new Nutricionista();
    private static List<IReceta> recetasDisponibles = new ArrayList<>();
    private static String nombre = "Lic. Carlos";

    private Nutricionista() {}

    public static String getNombre() {
        return Nutricionista.nombre;
    }

    public void agregarReceta(IReceta receta){
        recetasDisponibles.add(receta);
    }

    public static List<IReceta> getRecetasDisponibles() {
        return recetasDisponibles;
    }

    public static Nutricionista getInstance(){
        return instance;
    }


    public void visitar(Cliente cliente){
        IReceta recetaAdecuada = recetasDisponibles.stream()
        .filter(r -> cliente.leGustaReceta(r))
        .findFirst()
        .orElse(new Receta("Batido Mágico", nombre, 2000, 0));
        cliente.agregarReceta(recetaAdecuada);
    }
}
