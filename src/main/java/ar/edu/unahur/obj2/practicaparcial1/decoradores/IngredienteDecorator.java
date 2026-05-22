package ar.edu.unahur.obj2.practicaparcial1.decoradores;

import ar.edu.unahur.obj2.practicaparcial1.receta.IReceta;

public abstract class IngredienteDecorator implements IReceta{
    private final IReceta receta;

    public IngredienteDecorator(IReceta receta) {
        this.receta = receta;
    }

    @Override
    public Boolean esTradicional() {
        return receta.esTradicional();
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
        return receta.getNombre() + " con " + getNombreIngrediente();
    }

    protected abstract String getNombreIngrediente();

    @Override
    public Integer getValorNutricional() {
        return receta.getValorNutricional() + getValorAdicional();
    }

    protected abstract Integer getValorAdicional();


    
}
