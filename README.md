# 📚 CorreccionSegundoParcial — SmartLibrary

> Corrección del segundo parcial del curso **Programación II**.
> Implementación del sistema **SmartLibrary** aplicando patrones de diseño **estructurales** y el patrón de creación **Builder**, desarrollado en Java con pruebas unitarias por patrón.

---

## 📋 Información del curso

| Campo | Detalle |
|---|---|
| Curso | Programación II |
| Evaluación | Parcial 2 — Abril 2026 |
| Tema | Patrones de diseño estructurales + Builder |
| Lenguaje | Java 17 |
| Framework de pruebas | JUnit 5.10 |

---

## 🗂️ Estructura del repositorio

```
SmartLibrary/
├── src/
│   ├── main/java/com/smartlibrary/
│   │   ├── composite/
│   │   │   ├── ComponenteBiblioteca.java   ← Interfaz raíz (Composite)
│   │   │   └── Coleccion.java              ← Nodo compuesto
│   │   ├── model/
│   │   │   └── RecursoAcademico.java       ← Hoja del Composite + Builder interno
│   │   ├── adapter/
│   │   │   ├── RecursoExterno.java         ← Clase del proveedor externo
│   │   │   └── AdaptadorRecursoExterno.java
│   │   ├── proxy/
│   │   │   └── ProxyRecursoRestringido.java
│   │   ├── decorator/
│   │   │   ├── DecoradorRecurso.java       ← Base abstracta
│   │   │   ├── DecoradorMarcaAgua.java
│   │   │   ├── DecoradorCompresion.java
│   │   │   └── DecoradorProteccion.java
│   │   └── main/
│   │       └── Main.java                   ← Demostración completa
│   └── test/java/com/smartlibrary/
│       ├── model/       RecursoAcademicoBuilderTest.java
│       ├── composite/   ColeccionCompositeTest.java
│       ├── adapter/     AdaptadorRecursoExternoTest.java
│       ├── proxy/       ProxyRecursoRestringidoTest.java
│       └── decorator/   DecoradorRecursoTest.java
└── pom.xml
```

---

## 🧩 Patrones implementados

### i. Adapter — Integrar recurso de proveedor externo

**Problema:** Los recursos de proveedores externos llegan en un formato diferente al interno de SmartLibrary (`RecursoExterno` tiene `sizeBytes`, `resourceTitle`, etc.).

**Solución:** `AdaptadorRecursoExterno` implementa `ComponenteBiblioteca` y traduce el contrato externo al interno, convirtiendo bytes a MB y mapeando los campos al vocabulario del sistema.

```java
RecursoExterno externo = new RecursoExterno("EXT-001", "ML Fundamentals", "Andrew Ng", 52_428_800L);
ComponenteBiblioteca adaptado = new AdaptadorRecursoExterno(externo);

adaptado.getNombre();     // "ML Fundamentals"
adaptado.getTamanioMB();  // 50.0
```

---

### ii. Proxy — Control de acceso y carga diferida

**Problema:** Ciertos recursos son de acceso restringido o gran tamaño y no deben cargarse ni visualizarse sin antes validar permisos.

**Solución:** `ProxyRecursoRestringido` actúa como intermediario: implementa `ComponenteBiblioteca`, controla el acceso mediante `validarAcceso()` y aplica **lazy loading** — el recurso real solo se inicializa cuando realmente se necesita.

```java
ComponenteBiblioteca proxy = new ProxyRecursoRestringido(recursoRestringido);

proxy.validarAcceso("estudiante_juan"); // PERMITIDO ✅
proxy.validarAcceso("");                // DENEGADO  ❌
proxy.getTamanioMB();                   // → carga diferida aquí
```

---

### iii. Composite — Colecciones y recursos uniformes

**Problema:** La biblioteca maneja recursos individuales y colecciones (que a su vez pueden contener subcolecciones), y necesita tratarlos de forma uniforme.

**Solución:** La interfaz `ComponenteBiblioteca` es la raíz del árbol. `RecursoAcademico` es la hoja y `Coleccion` es el nodo compuesto. Cualquier operación (`getTamanioMB`, `validarAcceso`, `mostrar`) se propaga recursivamente por la jerarquía.

```java
Coleccion ciencias = new Coleccion("Ciencias de la Computación");
ciencias.agregar(libro);
ciencias.agregar(adaptado);

Coleccion biblioteca = new Coleccion("Biblioteca General");
biblioteca.agregar(ciencias);
biblioteca.agregar(multimedia);

biblioteca.getTamanioMB(); // suma recursiva de toda la jerarquía
```

---

### iv. Decorator — Funcionalidades opcionales apilables

**Problema:** Antes de entregar un recurso al usuario, la biblioteca puede necesitar agregarle marca de agua, compresión o protección adicional, sin modificar la clase base del recurso.

**Solución:** `DecoradorRecurso` es la clase abstracta base. Cada decorador concreto envuelve un `ComponenteBiblioteca` y sobreescribe solo el comportamiento que le corresponde. Los decoradores son **apilables**.

| Decorador | Efecto |
|---|---|
| `DecoradorMarcaAgua` | Agrega sello institucional al mostrar el recurso |
| `DecoradorCompresion` | Reduce el tamaño reportado al 70% |
| `DecoradorProteccion` | Añade una capa extra de validación de acceso |

```java
// Decoradores apilados: protección → compresión → marca de agua → recurso base
ComponenteBiblioteca completo =
    new DecoradorProteccion(
        new DecoradorCompresion(
            new DecoradorMarcaAgua(recurso, "SmartLibrary")),
        "ALTA");
```

---

### v. Builder — Construcción de recursos complejos

**Problema:** `RecursoAcademico` tiene múltiples campos (código, título, autor, editorial, año, ISBN, palabras clave, formato, tamaño, licencia, descripción, acceso restringido). Algunos son obligatorios y otros opcionales, lo que haría al constructor tradicional inmanejable.

**Solución:** `RecursoAcademico.Builder` separa la construcción del objeto en pasos encadenados. El constructor privado garantiza que solo el Builder puede instanciar `RecursoAcademico`.

```java
RecursoAcademico recurso = new RecursoAcademico.Builder(
        "RA-001", "Ingeniería de Software", "Ian Sommerville") // obligatorios
    .editorial("Pearson")
    .anio(2015)
    .isbn("978-0-13-394303-0")
    .formato("PDF")
    .tamanioMB(12.5)
    .accesoRestringido(false)
    .build();
```

---

## 🧪 Pruebas unitarias

Cada patrón tiene su propia clase de test bajo `src/test/`. Las pruebas verifican el **contrato del patrón**, no detalles de implementación.

| Clase de test | Patrón | Tests |
|---|---|---|
| `RecursoAcademicoBuilderTest` | Builder | 3 |
| `ColeccionCompositeTest` | Composite | 4 |
| `AdaptadorRecursoExternoTest` | Adapter | 4 |
| `ProxyRecursoRestringidoTest` | Proxy | 6 |
| `DecoradorRecursoTest` | Decorator | 7 |
| **Total** | | **24 ✅** |

### Ejecutar las pruebas

```bash
# Con Maven
mvn test

# Resultado esperado
[INFO] Tests run: 24, Failures: 0, Errors: 0, Skipped: 0
```

---

## ▶️ Cómo ejecutar el proyecto

### Requisitos

- Java 17 o superior
- Maven 3.6+ (opcional, para pruebas)

### Compilar y correr

```bash
# Compilar todas las clases
javac -d out $(find src/main -name "*.java")

# Ejecutar la demostración
java -cp out com.smartlibrary.main.Main
```

### Con Maven

```bash
mvn compile exec:java -Dexec.mainClass="com.smartlibrary.main.Main"
```

---

## 🏛️ Diagrama de clases (resumen)

```
<<interface>>
ComponenteBiblioteca
  + getNombre(): String
  + getTamanioMB(): double
  + validarAcceso(u: String): boolean
  + mostrar(ind: String): void
        ▲
        │ implements
   ┌────┴────────────────────────────────┐
   │              │                      │
Coleccion  RecursoAcademico      DecoradorRecurso (abstract)
(Composite)  (hoja + Builder)         │ extends
                                  ┌────┼────┐
                            MarcaAgua  Comp. Protec.

AdaptadorRecursoExterno  ──wraps──▶  RecursoExterno
ProxyRecursoRestringido  ──wraps──▶  ComponenteBiblioteca
```

---

## 📐 Resultados de aprendizaje cubiertos

- **R.A.1** — Construcción de aplicaciones basadas en programación orientada a objetos aplicando patrones de diseño.
- **R.A.2** — Identificación de requisitos funcionales y aplicación de principios éticos en el diseño de soluciones.
- **R.A.3** — Diseño y construcción de soluciones que mejoran la productividad mediante patrones estructurales.

---

## 👤 Autor

Curso Programación II — Facultad de Ingeniería de Sistemas y Computación  
Parcial 2 · Abril 2026
