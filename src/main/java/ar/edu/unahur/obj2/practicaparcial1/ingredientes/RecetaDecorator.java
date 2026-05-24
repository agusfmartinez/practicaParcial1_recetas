package ar.edu.unahur.obj2.practicaparcial1.ingredientes;

import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;

public abstract class RecetaDecorator implements IReceta {
    private final IReceta receta;

    public RecetaDecorator(IReceta receta) {
        this.receta = receta;
    }

    @Override
    public Integer getAniosTradicion() {
        return receta.getAniosTradicion();
    }

    @Override
    public String getAutor() {
        return receta.getAutor();
    }

    // Template method
    @Override
    public String getNombre() {
        return receta.getNombre() + " con " + nombreIngrediente();
    }

    protected abstract String nombreIngrediente();

    // Template method
    @Override
    public Integer getValorNutricionalBase() {
        return receta.getValorNutricionalBase() + valorAdicional();
    }

    protected abstract Integer valorAdicional();

    @Override
    public Boolean esTradicional() {
        return receta.esTradicional();
    }

    
}
