package org.example.composite;

/**
 * Interfaz raíz del patrón Composite.
 * Permite tratar recursos individuales y colecciones de forma uniforme.
 */
public interface ComponenteBiblioteca {

    String getNombre();

    double getTamanioMB();

    boolean validarAcceso(String usuario);

    void mostrar(String indentacion);
}
