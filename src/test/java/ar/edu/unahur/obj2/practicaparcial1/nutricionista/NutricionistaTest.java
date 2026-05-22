package ar.edu.unahur.obj2.practicaparcial1.nutricionista;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.practicaparcial1.cliente.Cliente;
import ar.edu.unahur.obj2.practicaparcial1.criterios.Tradicional;
import ar.edu.unahur.obj2.practicaparcial1.decoradores.SemillasDeChia;
import ar.edu.unahur.obj2.practicaparcial1.nutricionista.Nutricionista;
import ar.edu.unahur.obj2.practicaparcial1.receta.IReceta;
import ar.edu.unahur.obj2.practicaparcial1.receta.Receta;

public class NutricionistaTest {
    
    @Test
    void visitarAUnClienteDebeCrearBatidoMagico() {
        Cliente cliente = new Cliente(121212);
        Nutricionista nutricionista = Nutricionista.getInstance();
        
        nutricionista.visitar(cliente);
        IReceta recetaCliente = cliente.getRecetasRecibidas().get(0);

        assertEquals("Batido Magico", recetaCliente.getNombre());

    }

    @Test
    void unaRecetaDecoradaSePuedeEntregarAlCliente() {
        Cliente cliente = new Cliente(121212);
        Nutricionista nutricionista = Nutricionista.getInstance();

        IReceta polentaConSemilla = new SemillasDeChia(
            new Receta("Polenta", "Yo", 1000, 90)
        );

        nutricionista.agregarReceta(polentaConSemilla);
        cliente.setCriterio(Tradicional.getInstance());

        nutricionista.visitar(cliente);
        IReceta recetaCliente = cliente.getRecetasRecibidas().get(0);

        assertEquals("Polenta con Semillas de Chia", recetaCliente.getNombre());
        assertEquals(1490, recetaCliente.getValorNutricional());
    }

    @Test
    void testGetNombre() {

    }

    @Test
    void testSetNombre() {

    }

    @Test
    void testVisitar() {

    }
}
