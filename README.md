# Patitas Felices — Sistema de gestión de adopciones

Trabajo final de **Programación Avanzada** (Análisis de Sistemas — Escuela Da Vinci).
Autor: **Lucas Fernandez Pico**

Aplicación de escritorio en **Java + Swing** para que los empleados de la veterinaria "Patitas Felices"
gestionen las adopciones de mascotas: alta, historial, **modificación** y **eliminación**, con
persistencia en una base de datos relacional **H2** mediante el **patrón DAO**.

---

## Funcionalidades

| Módulo | Qué permite |
|---|---|
| **Login** | Ingreso de empleados registrados y registro de nuevos empleados. La sesión se mantiene con el Singleton `SesionEmpleado`. |
| **Nueva adopción** | Cargar los datos del adoptante (DNI, nombre, edad, dirección) y elegir una mascota **disponible**. Valida los datos, ejecuta el proceso de adopción de la especie y emite el **ticket**. Si el DNI ya existe, se actualizan los datos de ese adoptante en lugar de duplicarlo. |
| **Historial de adopciones** | Tabla con todas las adopciones (ordenable por columna) y un resumen por especie. |
| **Modificar adopción** | Doble clic o botón *Modificar...*: cambiar nombre, edad o dirección del adoptante, **cambiar la mascota asociada** o corregir la fecha. |
| **Eliminar adopción** | Pide confirmación y borra la adopción de forma inmediata en la base. |
| **Mascotas** | Alta de mascotas para adopción (perro, gato o conejo), listado con su estado (*Disponible* / *Adoptada*) y baja de mascotas disponibles. |

### Consistencia de los datos al modificar y eliminar

Las operaciones de escritura sobre una adopción se ejecutan en **una única transacción JDBC**
(`commit` / `rollback`) dentro de `AdopcionDAOImpl`, para que nunca quede la base a medio actualizar:

* **Alta**: crea o actualiza al adoptante (por DNI), marca la mascota como `disponible = FALSE` y registra la adopción.
  Si otra operación adoptó la mascota un instante antes, se cancela todo.
* **Modificación**:
  * Los datos del adoptante se actualizan en la tabla `adoptante`, así que el cambio se ve en **todas** sus adopciones.
  * Si cambia la mascota, se **reserva la nueva** (solo si está disponible) y se **libera la anterior**, que vuelve a estar disponible.
  * El DNI no se puede modificar porque identifica al adoptante.
* **Eliminación**:
  * Se borra la adopción y la mascota **vuelve a estar disponible** para adopción.
  * Si el adoptante no tiene otras adopciones, también se elimina, para no dejar registros huérfanos.
  * Si tiene otras adopciones, se conserva.
* **Mascotas**: una mascota **adoptada no se puede eliminar** porque está referenciada por una adopción.
  Primero hay que eliminar esa adopción.

Todas las operaciones de adopción exigen un **empleado logueado**. Si no hay sesión, se lanza `SesionNoIniciadaException`.

---

## Requisitos

* **JDK 17 o superior** (probado con JDK 25)
* **Maven 3.8+**
* No hace falta instalar ningún motor de base de datos: H2 es embebida y viene como dependencia de Maven.

## Compilar y ejecutar

### Desde la terminal (Maven)

```bash
# Compilar, correr los tests y generar el JAR ejecutable
mvn clean package

# Ejecutar la aplicación
java -jar target/veterinaria-2.0.jar
```

`mvn package` genera `target/veterinaria-2.0.jar` y copia la dependencia de H2 a `target/lib/`.
El JAR la encuentra solo gracias al `Class-Path` de su manifest.

En Windows, una vez compilado, también se puede abrir con doble clic en **`ejecutar.bat`**.

Otras opciones:

```bash
mvn test          # solo los tests JUnit 5
mvn exec:java     # ejecuta com.veterinaria.Main sin generar el JAR
```

### Desde Eclipse

1. *File → Import → Maven → Existing Maven Projects* y elegir la carpeta del proyecto.
2. Clic derecho sobre `src/main/java/com/veterinaria/Main.java` → *Run As → Java Application*.
3. Tests: clic derecho sobre `src/test/java` → *Run As → JUnit Test*.

### Primer ingreso

La primera vez que se ejecuta, el sistema crea la base y carga datos iniciales:

* Empleado: usuario **`admin`**, contraseña **`admin`**.
* Cinco mascotas disponibles para adoptar: *Firulais, Luna, Michi, Pelusa* y *Bunny*.

También se puede crear un empleado nuevo con el botón **Registrarse** de la pantalla de login.

---

## Base de datos: H2

| Parámetro | Valor |
|---|---|
| Motor | **H2 Database 2.2.224** (embebida, modo archivo) |
| URL JDBC | `jdbc:h2:<carpeta del programa>/veterinaria_db;AUTO_SERVER=TRUE` |
| Usuario / contraseña | `sa` / *(vacía)* |
| Archivo | `veterinaria_db.mv.db`, en la raíz del proyecto (o al lado del `.jar` si se lo copia a otra carpeta), sin importar desde dónde se lance la aplicación |
| Configuración | `com.veterinaria.database.DatabaseManager` (Singleton) |

* El esquema se crea automáticamente al iniciar (`CREATE TABLE IF NOT EXISTS`).
  Si existe una base de la versión anterior (parcial), se migra sola: se agrega la columna `mascota.disponible`
  y se marcan como adoptadas las mascotas que ya tenían una adopción.
* `AUTO_SERVER=TRUE` permite abrir la base con otra herramienta mientras la app está abierta,
  por ejemplo la consola de H2 o DBeaver, con la misma URL, usuario y contraseña.
* Se puede usar otra base con la propiedad de sistema `veterinaria.db.url`.
  Los tests la usan para trabajar sobre una base **en memoria** y no tocar la real:
  ```bash
  java -Dveterinaria.db.url=jdbc:h2:./otra_base -jar target/veterinaria-2.0.jar
  ```
* Para empezar de cero, cerrar la aplicación y borrar `veterinaria_db.mv.db`.

### Tablas

```
empleado  (id PK, nombre, usuario UNIQUE, password)
adoptante (id PK, nombre, edad, dni UNIQUE, direccion)
mascota   (id PK, nombre, especie, fecha_nacimiento, peso, disponible)
adopcion  (id PK, id_empleado FK, id_adoptante FK, id_mascota FK, fecha)
```

---

## Arquitectura

El proyecto se organiza con el patrón **MVC**, más una capa de servicios y otra de acceso a datos (DAO):

```
Vista (Swing) ──eventos──▶ Controlador ──▶ Servicio (reglas de negocio) ──DTO──▶ DAO (JDBC) ──▶ H2
     ▲                          │               │
     └──── actualiza ───────────┘        SesionEmpleado (Singleton)
```

```
src/main/java/com/veterinaria
├── Main.java                 Punto de entrada (SwingUtilities.invokeLater)
├── view/                     Vista: JFrame, JPanel, JDialog y table models. Sin lógica de negocio.
├── controller/               Controladores: escuchan eventos (ActionListener) y llaman a los servicios.
├── service/                  Casos de uso: AdopcionService, MascotaService, EmpleadoService.
├── session/                  SesionEmpleado (Singleton de la sesión del empleado).
├── proceso/                  Template Method del proceso de adopción + validaciones.
├── model/                    Entidades de dominio (Persona, Empleado, Adoptante, Mascota, Adopcion, ...).
├── dto/                      Transfer Objects, uno por entidad.
├── mapper/                   Conversión entidad <-> DTO.
├── dao/                      Interfaces DAO (GenericDAO<T,K> + una por entidad).
│   └── impl/                 Implementaciones JDBC (único lugar con código SQL).
├── database/                 DatabaseManager (Singleton de configuración y conexión).
└── exception/                Excepciones propias (jerarquía de AdopcionException + DAOException).
src/test/java/...             Tests JUnit 5.
docs/uml/                     Diagramas UML (imágenes PNG).
docs/capturas/                Capturas de pantalla de la aplicación.
```

### Patrones y conceptos aplicados

| Concepto | Dónde |
|---|---|
| **MVC** | `view` / `controller`, con servicios y modelo como capa de negocio. |
| **Singleton** | `SesionEmpleado` (sesión del empleado) y `DatabaseManager` (conexión). |
| **DAO + DTO** | Interfaces en `dao/`, implementaciones JDBC en `dao/impl/`, DTOs en `dto/`. Fuera de los DAO no hay acceso a la base. |
| **Template Method** | `ProcesoAdopcion.procesar()` es `final` y define los pasos. `ProcesoAdopcionPerro/Gato/Conejo` aportan los pasos de cada especie. |
| **Factory Method** | `MascotaFactory` crea `Perro`, `Gato` o `Conejo` según la `Especie`, buscando el constructor en un `EnumMap` (sin `switch` ni chequeos de tipo). |
| **State** | `EstadoMascota` (Saludable, Requiere cuidados especiales, En observación) cambia el comportamiento de la mascota. |
| **Herencia y clases abstractas** | `PersonaBase → Empleado / Adoptante`, `MascotaBase → Perro / Gato / Conejo`, `AbstractDAO`, `ListaTableModel<T>`. |
| **Polimorfismo** | `getIdentificacion()` y `getRol()` en las personas, `getRecomendacionesCuidado()` en las mascotas, `pasosEspecificos()` en el proceso de adopción, `Refrescable` en los controladores. |
| **Interfaces y métodos default** | `Persona` (con `default getDescripcion()`), `Mascota`, `EstadoMascota`, `Refrescable`, interfaces DAO. |
| **Encapsulamiento** | Atributos `private` con getters y setters. El DNI del adoptante y el usuario del empleado son `final`. |
| **Genéricos** | `GenericDAO<T, K>`, `ListaTableModel<T>`, `Contenedor<T extends ElementoContenedor>`, `OperacionJdbc<R>`. |
| **Colecciones** | `List`/`ArrayList` para historiales y listados, `TreeMap` para el resumen ordenado por especie, `Optional` en las búsquedas. |
| **Excepciones** | Checked propias: `AdopcionException` y sus subclases, `DAOException` (envuelve `SQLException`), `AutenticacionException`. También `try-catch-finally` con `rollback`, multi-catch en los controladores y *try-with-resources* en JDBC. |
| **JDBC seguro** | Siempre `PreparedStatement` con parámetros `?`, nunca concatenación de datos del usuario. |

---

## Diagramas UML

Los diagramas están en `docs/uml/` como imágenes:

| Diagrama | Imagen |
|---|---|
| Casos de uso | [01casosdeuso.png](docs/uml/01casosdeuso.png) |
| Clases: modelo de dominio | [02clasesdominio.png](docs/uml/02clasesdominio.png) |
| Clases: proceso de adopción y excepciones | [03clasesprocesoadopcion.png](docs/uml/03clasesprocesoadopcion.png) |
| Clases: MVC (vista, controlador, servicios, sesión) | [04clasesmvc.png](docs/uml/04clasesmvc.png) |
| Clases: persistencia (DAO + DTO) | [05clasespersistenciadao.png](docs/uml/05clasespersistenciadao.png) |
| Modelo de datos (tablas H2) | [06modelodedatos.png](docs/uml/06modelodedatos.png) |

![Modelo de dominio](docs/uml/02clasesdominio.png)

---

## Pruebas unitarias (JUnit 5)

Hay **38 tests** en `src/test/java`, con `@Test`, `@DisplayName`, `@BeforeEach`, `@AfterEach` y `@BeforeAll`,
y la estructura **GIVEN / WHEN / THEN**:

* `SesionEmpleadoTest`: Singleton, iniciar y cerrar sesión, acceso sin sesión.
* `MascotaTest`, `PersonaTest`: factory, polimorfismo, patrón State y el `Contenedor<T>` genérico.
* `ProcesoAdopcionTest`: Template Method y todas las validaciones (menor de edad, sin dirección, mascota no registrada o ya adoptada, fecha futura, sin empleado).
* `AdopcionServiceTest`: pruebas de integración contra H2 en memoria. Cubren alta, modificar la dirección, cambiar la mascota (libera y reserva), cambiar a una mascota ya adoptada (rechazado y sin cambios), eliminar (libera la mascota y borra el adoptante huérfano), eliminar conservando un adoptante con otras adopciones, eliminar una adopción inexistente y operar sin sesión.
* `MascotaServiceTest`, `EmpleadoServiceTest`: alta y baja de mascotas, login correcto e incorrecto, usuario duplicado.

```bash
mvn test
```

---

## Capturas de pantalla

**Login**

![Login](docs/capturas/01-login.png)

**Nueva adopción y ticket**

![Nueva adopción](docs/capturas/02-nueva-adopcion.png)

**Historial de adopciones**

![Historial](docs/capturas/03-historial.png)

**Modificar adopción** (cambiar datos del adoptante, mascota o fecha)

![Modificar adopción](docs/capturas/04-modificar-adopcion.png)

**Mascotas**

![Mascotas](docs/capturas/05-mascotas.png)

---

## Cambios respecto del parcial II

Además de agregar la modificación y la eliminación de adopciones, se corrigieron estos problemas de la entrega anterior:

* **Bug al registrar adopciones**: siempre se guardaban con `id_adoptante = 1` e `id_mascota = 1`, porque eran valores fijos en el código.
  Ahora se usan los IDs reales generados por la base.
* Solo se podían adoptar perros (el campo "especie" se ignoraba). Ahora se soportan perro, gato y conejo con `MascotaFactory`.
* `Perro` no heredaba de `MascotaBase` y quedaba con el estado en `null`. Ahora las tres especies heredan de la misma clase base.
* `Empleado` y `Adoptante` no usaban la jerarquía `Persona` / `PersonaBase`. Ahora heredan de ella.
* Se agregó el **Singleton de sesión** (`SesionEmpleado`). Antes el empleado se pasaba a mano entre ventanas.
* DAOs con **interfaces y DTOs**. Antes eran clases concretas sin contrato.
* Los errores de SQL ya no se "tragan" con `printStackTrace()`: se propagan como `DAOException` y se muestran al usuario.
* Dos persistencias en paralelo (un repositorio en memoria y la base) se unificaron en la base de datos.
* El ticket mostraba el nombre del adoptante en el campo "ID". Ahora muestra el DNI.
* Las pruebas eran `main` sueltos dentro de `src/main`. Se reemplazaron por tests JUnit 5 en `src/test/java`.
* Se eliminaron clases duplicadas o vacías (`Ticket.java` en la raíz, `Main_Auto`, `VeterinariaApp`, `RegistroAdopcion`).
* `pom.xml`: versión de Java unificada (17), se quitó la dependencia de iText que no se usaba, y se agregó el empaquetado del JAR ejecutable.
* `.classpath` de Eclipse alineado con la estructura Maven. Se agregó un `.gitignore` (sin `target/`, `bin/` ni archivos de base).
