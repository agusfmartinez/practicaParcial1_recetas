package ar.edu.unahur.obj2.practicaparcial1.recetas;

public interface IReceta {
    String getNombre();

    String getAutor();

    Integer getValorNutricionalBase();

    Integer getAniosTradicion();

    Boolean esTradicional();
}
