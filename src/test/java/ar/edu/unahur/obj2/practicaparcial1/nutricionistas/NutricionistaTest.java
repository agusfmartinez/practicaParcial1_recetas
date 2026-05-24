package ar.edu.unahur.obj2.practicaparcial1.nutricionistas;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.practicaparcial1.clientes.Cliente;
import ar.edu.unahur.obj2.practicaparcial1.criterios.ICriterio;
import ar.edu.unahur.obj2.practicaparcial1.criterios.Tradicional;
import ar.edu.unahur.obj2.practicaparcial1.ingredientes.SemillasDeChia;
import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;
import ar.edu.unahur.obj2.practicaparcial1.recetas.Receta;

public class NutricionistaTest {
    @Test
    void visitarAUnClienteDebeCrearBatidoMagico() {
        Cliente cliente = new Cliente(121212);
        Nutricionista nutricionista = Nutricionista.getInstance();
        
        nutricionista.visitar(cliente);
        IReceta recetaCliente = cliente.getRecetas().get(0);

        assertEquals("Batido Mágico", recetaCliente.getNombre());

    }

    @Test
    void unaRecetaDecoradaSePuedeEntregarAlCliente() {
        Cliente cliente = new Cliente(121212);
        Nutricionista nutricionista = Nutricionista.getInstance();

        IReceta polentaConSemilla = new SemillasDeChia(
            new Receta("Polenta", "Yo", 1000, 90)
        );

        nutricionista.agregarReceta(polentaConSemilla);
        ICriterio criterioTradicional = new Tradicional();
        cliente.setCriterio(criterioTradicional);

        nutricionista.visitar(cliente);
        IReceta recetaCliente = cliente.getRecetas().get(0);

        assertEquals("Polenta con Semillas de Chia", recetaCliente.getNombre());
        assertEquals(1490, recetaCliente.getValorNutricionalBase());
    }

    @Test
    void nombreYRecetasDisponiblesDeUnNutricionista() {
        Nutricionista nutricionista = Nutricionista.getInstance();

        IReceta polentaConSemilla = new SemillasDeChia(
            new Receta("Polenta", "Yo", 1000, 90)
        );

        nutricionista.agregarReceta(polentaConSemilla);
        Nutricionista.getRecetasDisponibles();
        assertEquals("Lic. Carlos", Nutricionista.getNombre());
    }


}
