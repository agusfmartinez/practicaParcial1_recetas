package ar.edu.unahur.obj2.practicaparcial1.clientes;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unahur.obj2.practicaparcial1.criterios.ComeTutti;
import ar.edu.unahur.obj2.practicaparcial1.criterios.ICriterio;
import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;

public class Cliente {
    private Integer dni;
    private ICriterio criterio = new ComeTutti();
    private final List<IReceta> recetas = new ArrayList<>();
    
    public Cliente(Integer dni, ICriterio criterio) {
        this.dni = dni;
        this.criterio = criterio;
    }

    public Cliente(Integer dni) {
        this.dni = dni;
    }

    public Integer getDni() {
        return dni;
    }

    public ICriterio getCriterio() {
        return criterio;
    }

    public void setCriterio(ICriterio criterio) {
        this.criterio = criterio;
    }

    public List<IReceta> getRecetas() {
        return recetas;
    }
    
    public void agregarReceta(IReceta receta){
        recetas.add(receta);
    }
    
    public Boolean leGustaReceta(IReceta receta){
        return criterio.leGusta(receta);
    }
}
