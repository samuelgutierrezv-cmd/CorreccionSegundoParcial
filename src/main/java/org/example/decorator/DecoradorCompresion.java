package org.example.decorator;

import org.example.composite.ComponenteBiblioteca;

/**
 * Decorator: aplica compresión al recurso, reduciendo su tamaño reportado.
 * No modifica el recurso original; solo altera el valor que se expone.
 */
public class DecoradorCompresion extends DecoradorRecurso {

    private static final double RATIO_COMPRESION = 0.70;

    public DecoradorCompresion(ComponenteBiblioteca componente) {
        super(componente);
    }

    @Override
    public double getTamanioMB() {
        return super.getTamanioMB() * RATIO_COMPRESION;
    }

    @Override
    public void mostrar(String ind) {
        super.mostrar(ind);
        System.out.printf("%s   🗜️  Comprimido → %.2f MB (ratio 70%%)%n",
                ind, getTamanioMB());
    }
}
