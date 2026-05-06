package org.example.proxy;

import org.example.composite.ComponenteBiblioteca;
import org.example.model.RecursoAcademico;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProxyTest {

    @Test
    void proxyDebeControlarAcceso() {

        ComponenteBiblioteca recurso =
                new RecursoAcademico.Builder("1","Privado","Autor")
                        .accesoRestringido(true)
                        .build();

        ComponenteBiblioteca proxy =
                new ProxyRecursoRestringido(recurso);

        assertTrue(proxy.validarAcceso("usuario_valido"));
        assertFalse(proxy.validarAcceso(""));
    }

    @Test
    void proxyDebeDelegarTamano() {

        ComponenteBiblioteca recurso =
                new RecursoAcademico.Builder("1","Libro","Autor")
                        .tamanioMB(25)
                        .build();

        ComponenteBiblioteca proxy =
                new ProxyRecursoRestringido(recurso);

        assertEquals(25.0, proxy.getTamanioMB(), 0.01);
    }
}