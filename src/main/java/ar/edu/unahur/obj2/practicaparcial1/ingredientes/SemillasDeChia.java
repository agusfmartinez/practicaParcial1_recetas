package ar.edu.unahur.obj2.practicaparcial1.ingredientes;

import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;

public class SemillasDeChia extends RecetaDecorator {

    public SemillasDeChia(IReceta receta) {
        super(receta);
    }

    @Override
    protected Integer valorAdicional() {
        return 490;
    }

    @Override
    protected String nombreIngrediente() {
        return "Semillas de Chia";
    }

}
