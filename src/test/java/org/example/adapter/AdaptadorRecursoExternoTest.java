package org.example.adapter;

import org.example.composite.ComponenteBiblioteca;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AdaptadorRecursoExternoTest {

    @Test
    void debeIntegrarRecursoExternoComoInterno() {

        RecursoExterno externo = new RecursoExterno(
                "EXT-1",
                "Machine Learning",
                "Andrew Ng",
                52428800 // 50 MB
        );

        ComponenteBiblioteca adaptado = new AdaptadorRecursoExterno(externo);

        assertEquals("Machine Learning", adaptado.getNombre());
        assertEquals(50.0, adaptado.getTamanioMB(), 0.01);
    }

    @Test
    void accesoExternoSiemprePermitido() {
        RecursoExterno externo = new RecursoExterno("1","Curso","Autor",1000);

        ComponenteBiblioteca adaptado = new AdaptadorRecursoExterno(externo);

        assertTrue(adaptado.validarAcceso("cualquiera"));
    }
}