package ar.edu.unahur.obj2.practicaparcial1.ingredientes;

import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;

public class FrutosSecos extends RecetaDecorator {

    public FrutosSecos(IReceta receta) {
        super(receta);
    }

    @Override
    protected Integer valorAdicional() {
        return 594;
    }

    @Override
    protected String nombreIngrediente() {
        return "Frutos Secos";
    }

}
