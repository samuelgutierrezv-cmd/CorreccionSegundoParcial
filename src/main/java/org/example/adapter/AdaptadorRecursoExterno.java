package org.example.adapter;

import org.example.composite.ComponenteBiblioteca;

/**
 * Patrón Adapter.
 * Convierte la interfaz de RecursoExterno (proveedor externo)
 * en ComponenteBiblioteca (interfaz interna de SmartLibrary).
 *
 * Permite gestionar recursos externos como si fueran propios.
 */
public class AdaptadorRecursoExterno implements ComponenteBiblioteca {

    private static final double BYTES_POR_MB = 1024.0 * 1024.0;

    private final RecursoExterno externo;

    public AdaptadorRecursoExterno(RecursoExterno externo) {
        this.externo = externo;
    }

    @Override
    public String getNombre() {
        return externo.getResourceTitle();
    }

    @Override
    public double getTamanioMB() {
        return externo.getSizeBytes() / BYTES_POR_MB;
    }

    @Override
    public boolean validarAcceso(String usuario) {
        return true; // recursos externos son de acceso libre por defecto
    }

    @Override
    public void mostrar(String ind) {
        System.out.printf("%s🌐 [EXTERNO] %s — %s | %.2f MB (ID: %s)%n",
                ind,
                externo.getResourceTitle(),
                externo.getResourceAuthor(),
                getTamanioMB(),
                externo.getExternalId());
    }
}
