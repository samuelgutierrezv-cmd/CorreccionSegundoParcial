package org.example.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RecursoAcademicoTest {

    @Test
    void builderDebeConstruirRecursoCorrectamente() {

        RecursoAcademico recurso =
                new RecursoAcademico.Builder("RA-1","Ingenieria","Autor")
                        .anio(2020)
                        .formato("PDF")
                        .tamanioMB(15)
                        .build();

        assertEquals("Ingenieria", recurso.getNombre());
        assertEquals(15, recurso.getTamanioMB());
        assertEquals(2020, recurso.getAnio());
    }

    @Test
    void accesoRestringidoFunciona() {

        RecursoAcademico recurso =
                new RecursoAcademico.Builder("1","Privado","Autor")
                        .accesoRestringido(true)
                        .build();

        assertTrue(recurso.validarAcceso("usuario"));
        assertFalse(recurso.validarAcceso(""));
    }
}