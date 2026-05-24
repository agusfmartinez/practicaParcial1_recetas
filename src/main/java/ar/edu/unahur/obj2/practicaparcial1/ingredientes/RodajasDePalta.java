package ar.edu.unahur.obj2.practicaparcial1.ingredientes;

import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;

public class RodajasDePalta extends RecetaDecorator {

    public RodajasDePalta(IReceta receta) {
        super(receta);
    }

    @Override
    protected Integer valorAdicional() {
        return 160;
    }

    @Override
    protected String nombreIngrediente() {
        return "Rodajas De Palta";
    }

}
