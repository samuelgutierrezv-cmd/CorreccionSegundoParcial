package org.example;

import org.example.adapter.AdaptadorRecursoExterno;
import org.example.adapter.RecursoExterno;
import org.example.composite.ComponenteBiblioteca;
import org.example.composite.Coleccion;
import org.example.decorator.DecoradorCompresion;
import org.example.decorator.DecoradorMarcaAgua;
import org.example.decorator.DecoradorProteccion;
import org.example.model.RecursoAcademico;
import org.example.proxy.ProxyRecursoRestringido;

import java.util.List;

/**
 * Punto de entrada de SmartLibrary.
 * Demuestra el funcionamiento de los 5 patrones implementados:
 *
 *   i.   Adapter   → integrar recurso externo al sistema
 *   ii.  Proxy     → acceso restringido y carga diferida
 *   iii. Composite → colecciones uniformes con recursos
 *   iv.  Decorator → funcionalidades opcionales apilables
 *   v.   Builder   → construccion de recursos complejos
 */
public class Main {

    public static void main(String[] args) {

        titulo("SmartLibrary — Demostracion de patrones de diseno");

        // ── v. BUILDER ──────────────────────────────────────────
        seccion("v. BUILDER — Construccion de RecursoAcademico");

        RecursoAcademico libro = new RecursoAcademico.Builder(
                    "RA-001", "Ingenieria de Software", "Ian Sommerville")
                .editorial("Pearson")
                .anio(2015)
                .isbn("978-0-13-394303-0")
                .palabrasClave(List.of("software", "ingenieria", "procesos"))
                .formato("PDF")
                .tamanioMB(12.5)
                .licencia("Propietaria")
                .descripcion("Texto clasico de ingenieria de software.")
                .build();

        RecursoAcademico libroRestringido = new RecursoAcademico.Builder(
                    "RA-002", "Algoritmos Avanzados", "Thomas H. Cormen")
                .editorial("MIT Press")
                .anio(2022)
                .isbn("978-0-262-04630-5")
                .formato("PDF")
                .tamanioMB(35.8)
                .licencia("Propietaria")
                .accesoRestringido(true)
                .build();

        RecursoAcademico audioLibro = new RecursoAcademico.Builder(
                    "RA-003", "Introduccion a la IA", "Pedro Lopez")
                .editorial("TechAudio")
                .anio(2023)
                .formato("MP3")
                .tamanioMB(80.0)
                .licencia("CC BY-SA")
                .build();

        libro.mostrar("");
        libroRestringido.mostrar("");
        audioLibro.mostrar("");

        // ── i. ADAPTER ──────────────────────────────────────────
        seccion("i. ADAPTER — Integrar recurso de proveedor externo");

        RecursoExterno externo = new RecursoExterno(
                "EXT-XYZ-9981",
                "Machine Learning Fundamentals",
                "Andrew Ng",
                52_428_800L);   // 50 MB en bytes

        ComponenteBiblioteca adaptado = new AdaptadorRecursoExterno(externo);
        adaptado.mostrar("");
        System.out.printf("  Tamano adaptado: %.2f MB%n", adaptado.getTamanioMB());

        // ── ii. PROXY ───────────────────────────────────────────
        seccion("ii. PROXY — Control de acceso y carga diferida");

        ComponenteBiblioteca proxy = new ProxyRecursoRestringido(libroRestringido);

        proxy.validarAcceso("estudiante_juan");   // debe ser PERMITIDO
        proxy.validarAcceso("");                  // debe ser DENEGADO
        proxy.mostrar("");

        // ── iii. COMPOSITE ──────────────────────────────────────
        seccion("iii. COMPOSITE — Colecciones y subcolecciones");

        Coleccion ciencias = new Coleccion("Ciencias de la Computacion");
        ciencias.agregar(libro);
        ciencias.agregar(adaptado);

        Coleccion multimedia = new Coleccion("Multimedia");
        multimedia.agregar(audioLibro);

        Coleccion biblioteca = new Coleccion("Biblioteca General SmartLibrary");
        biblioteca.agregar(ciencias);
        biblioteca.agregar(multimedia);
        biblioteca.agregar(proxy);

        biblioteca.mostrar("");
        System.out.printf("%nTamano total de la biblioteca: %.2f MB%n",
                biblioteca.getTamanioMB());

        // ── iv. DECORATOR ───────────────────────────────────────
        seccion("iv. DECORATOR — Funcionalidades opcionales apiladas");

        ComponenteBiblioteca conMarcaAgua =
                new DecoradorMarcaAgua(libro, "Universidad Nacional de Colombia");

        ComponenteBiblioteca comprimido =
                new DecoradorCompresion(adaptado);

        // Decoradores apilados: marca de agua + compresion + proteccion
        ComponenteBiblioteca completo =
                new DecoradorProteccion(
                    new DecoradorCompresion(
                        new DecoradorMarcaAgua(libroRestringido, "SmartLibrary")),
                    "ALTA");

        System.out.println("[ Solo marca de agua ]");
        conMarcaAgua.mostrar("");

        System.out.println("\n[ Solo compresion ]");
        comprimido.mostrar("");

        System.out.println("\n[ Marca de agua + Compresion + Proteccion ]");
        completo.mostrar("");
        completo.validarAcceso("docente_maria");

        titulo("Demostracion completada correctamente");
    }

    // ── Utilidades visuales ──────────────────────────────────

    private static void titulo(String texto) {
        System.out.println("\n" + "=".repeat(62));
        System.out.println("  " + texto);
        System.out.println("=".repeat(62));
    }

    private static void seccion(String texto) {
        System.out.println("\n--- " + texto + " ---");
    }
}
