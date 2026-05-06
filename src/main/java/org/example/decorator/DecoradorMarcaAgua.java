package org.example.decorator;

import org.example.composite.ComponenteBiblioteca;

/**
 * Decorator: agrega marca de agua institucional al recurso
 * sin modificar su clase base.
 */
public class DecoradorMarcaAgua extends DecoradorRecurso {

    private final String institucion;

    public DecoradorMarcaAgua(ComponenteBiblioteca componente, String institucion) {
        super(componente);
        this.institucion = institucion;
    }

    @Override
    public void mostrar(String ind) {
        super.mostrar(ind);
        System.out.printf("%s   💧 Marca de agua: © %s%n", ind, institucion);
    }
}
