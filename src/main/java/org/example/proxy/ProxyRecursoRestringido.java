package org.example.proxy;

import org.example.composite.ComponenteBiblioteca;

/**
 * Patrón Proxy.
 * Controla el acceso a recursos restringidos o de gran tamaño.
 *
 * Responsabilidades:
 *  - Carga diferida (lazy loading): el recurso real no se inicializa hasta que se necesita.
 *  - Control de acceso: valida permisos antes de exponer el contenido.
 */
public class ProxyRecursoRestringido implements ComponenteBiblioteca {

    private final ComponenteBiblioteca recursoReal;
    private boolean cargado = false;

    public ProxyRecursoRestringido(ComponenteBiblioteca recursoReal) {
        this.recursoReal = recursoReal;
    }

    // ── Control de carga diferida ────────────────────────────

    private void cargarSiNecesario() {
        if (cargado) return;
        System.out.printf("  [Proxy] Carga diferida: inicializando «%s»...%n",
                recursoReal.getNombre());
        cargado = true;
    }

    // ── ComponenteBiblioteca ─────────────────────────────────

    @Override
    public String getNombre() {
        return recursoReal.getNombre();
    }

    @Override
    public double getTamanioMB() {
        cargarSiNecesario();
        return recursoReal.getTamanioMB();
    }

    @Override
    public boolean validarAcceso(String usuario) {
        System.out.printf("  [Proxy] Verificando acceso de «%s»...%n", usuario);
        boolean permitido = recursoReal.validarAcceso(usuario);
        System.out.println("  [Proxy] Acceso " + (permitido ? "PERMITIDO ✅" : "DENEGADO ❌"));
        return permitido;
    }

    @Override
    public void mostrar(String ind) {
        cargarSiNecesario();
        System.out.print(ind + "🔒 [PROXY] ");
        recursoReal.mostrar("");
    }
}
