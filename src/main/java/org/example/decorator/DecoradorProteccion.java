package org.example.decorator;

import org.example.composite.ComponenteBiblioteca;

/**
 * Decorator: añade una capa adicional de verificación de permisos
 * antes de delegar al componente envuelto.
 */
public class DecoradorProteccion extends DecoradorRecurso {

    private final String nivel; // Ej: "ALTA", "MEDIA", "BAJA"

    public DecoradorProteccion(ComponenteBiblioteca componente, String nivel) {
        super(componente);
        this.nivel = nivel;
    }

    @Override
    public boolean validarAcceso(String usuario) {
        System.out.printf("  [Proteccion %s] Verificacion adicional para: %s%n", nivel, usuario);
        return super.validarAcceso(usuario);
    }

    @Override
    public void mostrar(String ind) {
        super.mostrar(ind);
        System.out.printf("%s   🛡️  Proteccion: %s%n", ind, nivel);
    }
}
