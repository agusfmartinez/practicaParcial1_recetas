package ar.edu.unahur.obj2.practicaparcial1.criterios;

import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;

// Strategy
public interface ICriterio {
    Boolean leGusta(IReceta receta);
}
