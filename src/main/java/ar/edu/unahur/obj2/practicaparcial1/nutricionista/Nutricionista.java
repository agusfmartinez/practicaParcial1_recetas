package ar.edu.unahur.obj2.practicaparcial1.nutricionista;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unahur.obj2.practicaparcial1.cliente.Cliente;
import ar.edu.unahur.obj2.practicaparcial1.receta.IReceta;
import ar.edu.unahur.obj2.practicaparcial1.receta.Receta;

// singleton
public class Nutricionista {
    // static, aplica para todas la clases hijas
    private static Nutricionista instance = new Nutricionista();
    private static List<IReceta> recetas = new ArrayList<>();
    private static String nombreAutor = "Lic. Escofier";

    private Nutricionista() {}

    public static String getNombre() {
        return nombreAutor;
    }

    public static void setNombre(String nombre) {
        Nutricionista.nombreAutor = nombre;
    }

    public void agregarReceta(IReceta receta){
        recetas.add(receta);
    }

    public static Nutricionista getInstance(){
        return instance;
    }

    public void visitar(Cliente cliente){
        IReceta recetaAEntregar = recetas.stream()
        .filter(r -> cliente.leGustaLaReceta(r))
        .findFirst()
        .orElse(new Receta("Batido Magico", nombreAutor, 2000, 0));

        cliente.recibirReceta(recetaAEntregar);
    }
}
