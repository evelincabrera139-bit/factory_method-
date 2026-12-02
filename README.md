# ☕ Cafetería The Bear — Patrón Factory Method (Método fábrica)

![Cappuccino con arte latte](docs/infografias/fotos/fabrica-metodo-cappuccino.jpg)
<sub>Foto: Frettie (CC BY 3.0). Créditos completos en [`docs/infografias/fotos/CREDITOS.md`](docs/infografias/fotos/CREDITOS.md).</sub>

Proyecto independiente de la materia de **Patrones de diseño**. Pone en práctica el patrón creacional
**Factory Method** mediante el caso de uso **CU-02 · Atender pedidos de bebidas por estación** de la **Cafetería The Bear**:
Cada **estación de la barra** (café caliente, bar frío y té) decide qué bebida crear.

El proyecto se construyó con un **[flujo agéntico](flujo-agentico/README.md)**: una cadena de agentes
especializados (analista → arquitecto UML → desarrollador → tester → revisor → documentador) con
compuertas de calidad automáticas entre cada uno.

---

## Contenido

1. [El patrón y su caso de uso](#1-el-patrón-y-su-caso-de-uso)
2. [Requisitos](#2-requisitos)
3. [Cómo compilar, probar y ejecutar](#3-cómo-compilar-probar-y-ejecutar)
4. [Estructura de archivos](#4-estructura-de-archivos)
5. [Diagramas UML](#5-diagramas-uml)
6. [Documentación e infografía](#6-documentación-e-infografía)
7. [Flujo agéntico](#7-flujo-agéntico)
8. [Convenciones del código](#8-convenciones-del-código)

---

## 1. El patrón y su caso de uso

**Definición conceptual:** Define una **interfaz para crear un objeto**, pero deja que **las subclases decidan qué clase instanciar**. Permite que una clase delegue la creación en sus subclases.

**Problema en la cafetería:** La barra se divide en estaciones (café caliente, bar frío y té). El proceso de **atender** un pedido es idéntico —crear, verificar la receta, registrar—, pero cada estación prepara una bebida distinta. Un `if/switch` por tipo de bebida crecería con cada estación nueva.

**Solución aplicada:** `EstacionBebidas` (creador abstracto) implementa `atenderPedido()` y declara el método fábrica abstracto `crearBebida(Tamanio)`. Cada estación concreta lo sobrescribe y devuelve su producto: `Cappuccino`, `ColdBrew` o `TeChaiLatte`.

| Rol en el patrón | Clase(s) | Responsabilidad |
|---|---|---|
| Producto | `Bebida` / `BebidaBase` | Interfaz común de lo que se crea. |
| Producto concreto | `Cappuccino`, `ColdBrew`, `TeChaiLatte` | Bebidas reales. |
| Creador | `EstacionBebidas` | Declara `crearBebida()` y lo usa en `atenderPedido()`. |
| Creador concreto | `EstacionCafeCaliente`, `EstacionBarFrio`, `EstacionTe` | Deciden qué bebida crear. |

Guía completa: [`docs/patrones/02-fabrica-metodo.md`](docs/patrones/02-fabrica-metodo.md) ·
Especificación del caso de uso: [`flujo-agentico/especificacion-casos-de-uso.md`](flujo-agentico/especificacion-casos-de-uso.md)

## 2. Requisitos

- **Java 17** o superior (probado con OpenJDK 21).
- Opcional: **Maven 3.8+** (también se puede trabajar solo con los scripts).
- Opcional: **Graphviz** y **Python 3** para regenerar los diagramas.

Las bibliotecas de prueba (JUnit 4.13.2 y Hamcrest 1.3) vienen en [`lib/`](lib/) para trabajar sin internet.

## 3. Cómo compilar, probar y ejecutar

### En Visual Studio Code

1. Instala el **JDK 17+** (adoptium.net) y la extensión **"Extension Pack for Java"** de Microsoft.
2. **File → Open Folder…** y elige **esta carpeta** (la que contiene `pom.xml`). Espera a que abajo diga *Java: Ready*.
3. Abre `src/main/java/com/thebear/cafeteria/AplicacionCafeteria.java` y presiona **Run** (o **F5**).
4. Para las pruebas: ícono del matraz 🧪 (**Testing**) → ▶ **Run Tests**.

### Con los scripts (Linux, macOS o Git Bash en Windows)

```bash
./scripts/compilar.sh             # compila con -Xlint:all -Werror
./scripts/probar.sh               # ejecuta las 9 pruebas JUnit
./scripts/ejecutar.sh             # demostración del caso de uso
./flujo-agentico/orquestador.sh   # flujo completo con 7 compuertas de calidad
```

### En Windows con PowerShell

```powershell
mkdir build\clases
javac -encoding UTF-8 -d build\clases (Get-ChildItem -Recurse src\main\java\*.java).FullName
java -cp build\clases com.thebear.cafeteria.AplicacionCafeteria
```

### Con Maven

```bash
mvn test                       # compila y prueba
mvn -q compile exec:java       # ejecuta la demostración
```

### Resultado esperado

```text
==============================================
   CAFETERÍA THE BEAR · Patrón Factory Method
==============================================

▶ CU-02 Atender pedidos de bebidas por estación  [Factory Method]
----------------------------------------------
  Estación de café caliente → Cappuccino MEDIANO (355 ml) - $66.00 MXN
     Pasos: Moler 18 g de café de especialidad | Extraer doble shot de espresso | Texturizar leche entera a 65 °C | Verter la leche formando arte latte
  Bar frío → Cold Brew GRANDE (473 ml) - $84.00 MXN
     Pasos: Tomar concentrado reposado 18 horas en frío | Llenar el vaso con hielo | Servir concentrado y completar con agua filtrada
  Estación de té → Chai Latte CHICO (240 ml) - $58.00 MXN
     Pasos: Infusionar té negro con canela, cardamomo y jengibre | Endulzar con miel de agave | Agregar leche vaporizada
```

## 4. Estructura de archivos

```text
02-fabrica-metodo/
├── docs/                                                   ← documentación
│   ├── infografias/                                        ← infografía en imagen PNG
│   │   ├── fotos/                                          ← fotografías reales usadas + CREDITOS.md
│   │   ├── fuentes/                                        ← contenido.json y generador de la infografía
│   │   │   ├── contenido.json
│   │   │   └── generar_infografias.py
│   │   ├── 02-fabrica-metodo.png                           ← INFOGRAFÍA del patrón (imagen)
│   │   └── README.md                                       ← explicación de la infografía
│   ├── patrones/
│   │   └── 02-fabrica-metodo.md                            ← guía del patrón (definición, UML, código…)
│   └── uml/                                                ← diagramas UML
│       ├── fuentes/                                        ← fuentes editables (.dot y .py)
│       │   ├── 00-paquetes.dot
│       │   ├── 02-fabrica-metodo.dot
│       │   ├── 06-casos-de-uso.dot
│       │   └── 07-secuencia-cu-02.py
│       ├── imagenes/                                       ← diagramas SVG y PNG generados
│       └── README.md                                       ← índice de diagramas y notación
├── flujo-agentico/                                         ← flujo agéntico con compuertas de calidad
│   ├── agentes/                                            ← definición de los 6 agentes
│   │   ├── 01-analista-dominio.md
│   │   ├── 02-arquitecto-uml.md
│   │   ├── 03-desarrollador-java.md
│   │   ├── 04-tester-qa.md
│   │   ├── 05-revisor-calidad.md
│   │   └── 06-documentador.md
│   ├── reportes/                                           ← reporte de ejecución del orquestador
│   │   └── reporte-ejecucion.md
│   ├── especificacion-casos-de-uso.md                      ← entregable del Analista (entrada del flujo)
│   ├── instalar-agentes.sh                                 ← instala los agentes en .claude/agents
│   ├── orquestador.sh                                      ← ejecuta las 7 compuertas de calidad
│   └── README.md                                           ← explicación del flujo y diagrama
├── lib/                                                    ← junit-4.13.2.jar y hamcrest-core-1.3.jar (pruebas sin internet)
├── scripts/                                                ← scripts de compilación, pruebas, ejecución y diagramas
│   ├── compilar.sh                                         ← compila con -Xlint:all -Werror
│   ├── comun.sh                                            ← variables compartidas por los scripts
│   ├── ejecutar.sh                                         ← ejecuta la demostración
│   ├── generar-diagramas.sh                                ← regenera los diagramas UML
│   └── probar.sh                                           ← ejecuta las pruebas JUnit
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── thebear/
│   │               └── cafeteria/
│   │                   ├── casosdeuso/
│   │                   │   ├── CasoDeUso.java              ← contrato común de los casos de uso
│   │                   │   ├── CasoUsoAtenderBebidas.java  ← CU-02 Atender pedidos de bebidas por estación
│   │                   │   └── package-info.java
│   │                   ├── fabricametodo/                  ← PATRÓN FACTORY METHOD
│   │                   │   ├── Bebida.java
│   │                   │   ├── BebidaBase.java
│   │                   │   ├── Cappuccino.java
│   │                   │   ├── ColdBrew.java
│   │                   │   ├── EstacionBarFrio.java
│   │                   │   ├── EstacionBebidas.java
│   │                   │   ├── EstacionCafeCaliente.java
│   │                   │   ├── EstacionTe.java
│   │                   │   ├── package-info.java
│   │                   │   ├── Tamanio.java
│   │                   │   └── TeChaiLatte.java
│   │                   ├── util/
│   │                   │   ├── Moneda.java                 ← dinero con BigDecimal
│   │                   │   └── package-info.java
│   │                   ├── AplicacionCafeteria.java        ← punto de entrada (main)
│   │                   └── package-info.java               ← documentación del paquete raíz
│   └── test/
│       └── java/
│           └── com/
│               └── thebear/
│                   └── cafeteria/
│                       ├── casosdeuso/
│                       │   └── CasosDeUsoTest.java         ← prueba de integración del caso de uso
│                       └── fabricametodo/
│                           └── EstacionBebidasTest.java    ← pruebas del patrón Factory Method
├── .gitattributes                                          ← fin de línea y archivos binarios
├── .gitignore                                              ← exclusiones de Git
├── pom.xml                                                 ← configuración Maven (Java 17, JUnit 4)
└── README.md                                               ← este documento
```

Regla de organización: el patrón vive en su propio paquete (`com.thebear.cafeteria.fabricametodo`); el caso de uso
(`casosdeuso`) lo utiliza y `AplicacionCafeteria` lo ejecuta (ver [diagrama de paquetes](docs/uml/imagenes/00-paquetes.svg)).

## 5. Diagramas UML

![Diagrama de clases Factory Method](docs/uml/imagenes/02-fabrica-metodo.png)

| | |
|---|---|
| ![Paquetes](docs/uml/imagenes/00-paquetes.png) | ![Casos de uso](docs/uml/imagenes/06-casos-de-uso.png) |

- Diagrama de secuencia del caso de uso: [SVG](docs/uml/imagenes/07-secuencia-cu-02.svg) · [PNG](docs/uml/imagenes/07-secuencia-cu-02.png)
- Índice y notación: [`docs/uml/README.md`](docs/uml/README.md)

## 6. Documentación e infografía

- **Guía del patrón** ([`docs/patrones/02-fabrica-metodo.md`](docs/patrones/02-fabrica-metodo.md)): definición conceptual, problema, solución,
  participantes, diagrama, código, ventajas, desventajas y cuándo usarlo.
- **Infografía** ([`docs/infografias/02-fabrica-metodo.png`](docs/infografias/02-fabrica-metodo.png)): imagen PNG con la definición conceptual
  y **fotografías reales** de cafetería (créditos en [`fotos/CREDITOS.md`](docs/infografias/fotos/CREDITOS.md)).
- **Javadoc**: `javadoc -d build/javadoc -sourcepath src/main/java -subpackages com.thebear.cafeteria`.

![Infografía Factory Method](docs/infografias/02-fabrica-metodo.png)

## 7. Flujo agéntico

| # | Agente | Compuerta |
|---|--------|-----------|
| 1 | Analista de dominio | La especificación describe CU-02 y el patrón Factory Method |
| 2 | Arquitecto UML | 4 diagramas generados |
| 3 | Desarrollador Java | Compila sin advertencias |
| 4 | Tester QA | 9/9 pruebas en verde |
| 5 | Revisor de calidad | 0 avisos de Javadoc, código en español |
| 6 | Documentador | README, guía e infografía completas |
| 7 | Integrador | El caso de uso se ejecuta |

Detalles y cómo usar los agentes para **construir casos de uso nuevos**:
[`flujo-agentico/README.md`](flujo-agentico/README.md).

## 8. Convenciones del código

- **Todo en español**: clases, métodos, variables, mensajes y comentarios.
- **Javadoc en cada clase, método y atributo**, explicando el rol que cumple dentro del patrón; verificado con `javadoc -Xdoclint:all` (0 avisos).
- Compilación con `-Xlint:all -Werror` (0 advertencias).
- Dinero con `BigDecimal` (clase `util.Moneda`), nunca `double`.
- El caso de uso devuelve una **bitácora** (`List<String>`) para poder imprimirla y probarla.

---

<sub>Proyecto académico. "The Bear" es el nombre de la cafetería del proyecto personal; las fotografías
son reales, de licencia libre y se acreditan en `docs/infografias/fotos/CREDITOS.md`.</sub>
