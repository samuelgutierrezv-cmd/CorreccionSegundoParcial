package org.example.composite;

import org.example.adapter.AdaptadorRecursoExterno;
import org.example.adapter.RecursoExterno;
import org.example.model.RecursoAcademico;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ColeccionTest {

    @Test
    void bibliotecaDebeSumarRecursosInternosYExternos() {

        RecursoAcademico libro = new RecursoAcademico.Builder("1","Libro","Autor")
                .tamanioMB(10)
                .build();

        RecursoExterno externo = new RecursoExterno(
                "EXT","Curso","Autor",10485760 // 10MB
        );

        ComponenteBiblioteca adaptado =
                new AdaptadorRecursoExterno(externo);

        Coleccion biblioteca = new Coleccion("Biblioteca");

        biblioteca.agregar(libro);
        biblioteca.agregar(adaptado);

        assertEquals(20.0, biblioteca.getTamanioMB(), 0.01);
    }

    @Test
    void validarAccesoDebeFallarSiUnElementoEsRestringido() {

        RecursoAcademico libre =
                new RecursoAcademico.Builder("1","A","B").build();

        RecursoAcademico restringido =
                new RecursoAcademico.Builder("2","C","D")
                        .accesoRestringido(true)
                        .build();

        Coleccion coleccion = new Coleccion("Test");

        coleccion.agregar(libre);
        coleccion.agregar(restringido);

        assertFalse(coleccion.validarAcceso(""));
    }
}