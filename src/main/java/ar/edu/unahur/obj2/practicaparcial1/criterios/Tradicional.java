package ar.edu.unahur.obj2.practicaparcial1.criterios;

import ar.edu.unahur.obj2.practicaparcial1.receta.IReceta;

// Singleton
public class Tradicional implements ICriterio {
    private static Tradicional instance = new Tradicional();
    
    public Tradicional() {
    }

    public static Tradicional getInstance() {return instance;}

    @Override
    public Boolean leGusta(IReceta receta) {
        return Boolean.valueOf(receta.esTradicional());
    }

    

}
