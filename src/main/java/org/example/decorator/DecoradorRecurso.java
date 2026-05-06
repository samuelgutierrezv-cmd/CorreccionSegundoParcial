package org.example.decorator;

import org.example.composite.ComponenteBiblioteca;

/**
 * Clase base abstracta del patrón Decorator.
 * Envuelve un ComponenteBiblioteca y delega todas las operaciones por defecto.
 *
 * Las subclases sobreescriben solo lo que necesitan modificar.
 */
public abstract class DecoradorRecurso implements ComponenteBiblioteca {

    protected final ComponenteBiblioteca componente;

    protected DecoradorRecurso(ComponenteBiblioteca componente) {
        this.componente = componente;
    }

    @Override
    public String getNombre() {
        return componente.getNombre();
    }

    @Override
    public double getTamanioMB() {
        return componente.getTamanioMB();
    }

    @Override
    public boolean validarAcceso(String usuario) {
        return componente.validarAcceso(usuario);
    }

    @Override
    public void mostrar(String ind) {
        componente.mostrar(ind);
    }
}
