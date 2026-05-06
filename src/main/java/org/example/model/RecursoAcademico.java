package org.example.model;

import org.example.composite.ComponenteBiblioteca;

import java.util.ArrayList;
import java.util.List;

/**
 * Hoja del Composite y producto del Builder.
 * Representa un recurso académico concreto (libro, artículo, audiolibro).
 *
 * El constructor es privado: solo Builder puede instanciar esta clase.
 */
public class RecursoAcademico implements ComponenteBiblioteca {

    private final String  codigo;
    private final String  titulo;
    private final String  autor;
    private final String  editorial;
    private final int     anio;
    private final String  isbn;
    private final List<String> palabrasClave;
    private final String  formato;
    private final double  tamanioMB;
    private final String  licencia;
    private final String  descripcion;
    private final boolean accesoRestringido;

    private RecursoAcademico(Builder b) {
        this.codigo            = b.codigo;
        this.titulo            = b.titulo;
        this.autor             = b.autor;
        this.editorial         = b.editorial;
        this.anio              = b.anio;
        this.isbn              = b.isbn;
        this.palabrasClave     = List.copyOf(b.palabrasClave);
        this.formato           = b.formato;
        this.tamanioMB         = b.tamanioMB;
        this.licencia          = b.licencia;
        this.descripcion       = b.descripcion;
        this.accesoRestringido = b.accesoRestringido;
    }

    // ── ComponenteBiblioteca ─────────────────────────────────

    @Override
    public String getNombre() {
        return titulo;
    }

    @Override
    public double getTamanioMB() {
        return tamanioMB;
    }

    @Override
    public boolean validarAcceso(String usuario) {
        if (!accesoRestringido) return true;
        System.out.println("  [Acceso] Recurso restringido. Validando usuario: " + usuario);
        return usuario != null && !usuario.isBlank();
    }

    @Override
    public void mostrar(String ind) {
        System.out.printf("%s📄 [%s] %s — %s (%d) | %.1f MB | ISBN: %s%n",
                ind, formato, titulo, autor, anio, tamanioMB, isbn);
    }

    // ── Getters ──────────────────────────────────────────────

    public String  getCodigo()            { return codigo; }
    public String  getTitulo()            { return titulo; }
    public String  getAutor()             { return autor; }
    public String  getEditorial()         { return editorial; }
    public int     getAnio()              { return anio; }
    public String  getIsbn()              { return isbn; }
    public List<String> getPalabrasClave(){ return palabrasClave; }
    public String  getFormato()           { return formato; }
    public String  getLicencia()          { return licencia; }
    public String  getDescripcion()       { return descripcion; }
    public boolean isAccesoRestringido()  { return accesoRestringido; }

    // ── Builder ───────────────────────────────────────────────

    /**
     * Patrón Builder: permite construir RecursoAcademico
     * con campos obligatorios fijos y opcionales encadenados.
     */
    public static class Builder {

        // Obligatorios
        private final String codigo;
        private final String titulo;
        private final String autor;

        // Opcionales con valores por defecto
        private String editorial         = "Sin editorial";
        private int    anio              = 2024;
        private String isbn              = "N/A";
        private List<String> palabrasClave = new ArrayList<>();
        private String formato           = "PDF";
        private double tamanioMB         = 0.0;
        private String licencia          = "CC BY";
        private String descripcion       = "";
        private boolean accesoRestringido = false;

        public Builder(String codigo, String titulo, String autor) {
            this.codigo = codigo;
            this.titulo = titulo;
            this.autor  = autor;
        }

        public Builder editorial(String e)            { this.editorial = e;         return this; }
        public Builder anio(int a)                    { this.anio = a;              return this; }
        public Builder isbn(String i)                 { this.isbn = i;              return this; }
        public Builder palabrasClave(List<String> p)  { this.palabrasClave = p;     return this; }
        public Builder formato(String f)              { this.formato = f;           return this; }
        public Builder tamanioMB(double t)            { this.tamanioMB = t;         return this; }
        public Builder licencia(String l)             { this.licencia = l;          return this; }
        public Builder descripcion(String d)          { this.descripcion = d;       return this; }
        public Builder accesoRestringido(boolean r)   { this.accesoRestringido = r; return this; }

        public RecursoAcademico build() {
            return new RecursoAcademico(this);
        }
    }
}
