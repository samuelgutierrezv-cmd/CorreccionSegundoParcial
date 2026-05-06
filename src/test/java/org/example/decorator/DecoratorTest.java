package org.example.decorator;

import org.example.composite.ComponenteBiblioteca;
import org.example.model.RecursoAcademico;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DecoratorTest {

    @Test
    void compresionReduceTamano() {

        ComponenteBiblioteca recurso =
                new RecursoAcademico.Builder("1","Libro","Autor")
                        .tamanioMB(100)
                        .build();

        ComponenteBiblioteca comprimido =
                new DecoradorCompresion(recurso);

        assertEquals(70.0, comprimido.getTamanioMB(), 0.01);
    }

    @Test
    void decoradoresApiladosMantienenComportamiento() {

        ComponenteBiblioteca recurso =
                new RecursoAcademico.Builder("1","Libro","Autor")
                        .tamanioMB(100)
                        .build();

        ComponenteBiblioteca decorado =
                new DecoradorProteccion(
                        new DecoradorCompresion(
                                new DecoradorMarcaAgua(recurso,"Uni")),
                        "ALTA"
                );

        assertEquals(70.0, decorado.getTamanioMB(), 0.01);
    }

    @Test
    void proteccionRespetaValidacionOriginal() {

        ComponenteBiblioteca recurso =
                new RecursoAcademico.Builder("1","Privado","Autor")
                        .accesoRestringido(true)
                        .build();

        ComponenteBiblioteca protegido =
                new DecoradorProteccion(recurso,"ALTA");

        assertTrue(protegido.validarAcceso("usuario"));
        assertFalse(protegido.validarAcceso(""));
    }
}