package org.example;

import org.example.adapter.AdaptadorRecursoExterno;
import org.example.adapter.RecursoExterno;
import org.example.composite.Coleccion;
import org.example.composite.ComponenteBiblioteca;
import org.example.decorator.DecoradorCompresion;
import org.example.model.RecursoAcademico;
import org.example.proxy.ProxyRecursoRestringido;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SmartLibraryTest {

    @Test
    void flujoCompletoSistemaFunciona() {

        // Builder
        RecursoAcademico libro =
                new RecursoAcademico.Builder("1","Libro","Autor")
                        .tamanioMB(10)
                        .build();

        // Adapter
        RecursoExterno externo =
                new RecursoExterno("EXT","Curso","Autor",10485760); //10MB

        ComponenteBiblioteca adaptado =
                new AdaptadorRecursoExterno(externo);

        // Proxy
        ComponenteBiblioteca proxy =
                new ProxyRecursoRestringido(
                        new RecursoAcademico.Builder("2","Privado","Autor")
                                .accesoRestringido(true)
                                .tamanioMB(20)
                                .build()
                );

        // Decorator
        ComponenteBiblioteca comprimido =
                new DecoradorCompresion(libro); // 7MB

        // Composite
        Coleccion biblioteca = new Coleccion("Biblioteca");

        biblioteca.agregar(comprimido);
        biblioteca.agregar(adaptado);
        biblioteca.agregar(proxy);

        // Assertions
        assertEquals(7 + 10 + 20, biblioteca.getTamanioMB(), 0.01);

        assertTrue(proxy.validarAcceso("usuario"));
        assertFalse(proxy.validarAcceso(""));
    }
}