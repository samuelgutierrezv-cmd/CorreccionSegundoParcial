package org.example.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * Nodo compuesto del patrón Composite.
 * Representa colecciones y subcolecciones temáticas.
 * Delega operaciones a sus hijos recursivamente.
 */
public class Coleccion implements ComponenteBiblioteca {

    private final String nombre;
    private final List<ComponenteBiblioteca> hijos = new ArrayList<>();

    public Coleccion(String nombre) {
        this.nombre = nombre;
    }

    public void agregar(ComponenteBiblioteca componente) {
        hijos.add(componente);
    }

    public void quitar(ComponenteBiblioteca componente) {
        hijos.remove(componente);
    }

    public List<ComponenteBiblioteca> getHijos() {
        return List.copyOf(hijos);
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double getTamanioMB() {
        return hijos.stream()
                .mapToDouble(ComponenteBiblioteca::getTamanioMB)
                .sum();
    }

    @Override
    public boolean validarAcceso(String usuario) {
        return hijos.stream()
                .allMatch(h -> h.validarAcceso(usuario));
    }

    @Override
    public void mostrar(String ind) {
        System.out.printf("%s📁 Coleccion: %s | Total: %.2f MB%n",
                ind, nombre, getTamanioMB());
        hijos.forEach(h -> h.mostrar(ind + "    "));
    }
}
