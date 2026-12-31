# PersistenceJourney

Novela interactiva de consola escrita en Java. Proyecto educativo: la arquitectura viene predefinida y el alumno practica, por fases, con diferentes tipos de persistencia de datos. El objetivo es adquirir resultados de aprendizaje del módulo de Acceso a Datos de DAM (IFC32).

## Estado actual

> Alcance actual: el flujo de juego funciona en memoria con catálogo provisional. No hay pruebas automatizadas (`src/test`), ni integración real de SQLite/JSON en el arranque de la aplicación.

### Fase 1 — Aplicación de consola
- Aplicación de consola con menú principal (`view`, `controller`, `app`).

### Fase 2 — Modelo de dominio y flujo jugable
- Modelo de dominio narrativo en `es.dam.persistencejourney.model`. Entidades: `Partida`, `Dificultad`, `Personaje`, `Escena`, `Opcion`, `Destino`, `Efecto`, `OpcionEfecto`, `EfectoObjeto`, `EfectoSalud`, `EfectoReputacion`, `Historial`, `Inventario`, `Objeto`, `Reputacion`, `Idioma`, `EscenaTexto`, `OpcionTexto` y `TipoEscena`; `Condicion` está en `model.condition`, y `model.enums` contiene `Caracteristica` y `OperacionObjeto`. Los identificadores son `long` positivos y el inventario acumula cantidades por objeto.
- El personaje jugador tiene un identificador único, nombre, género, una característica predominante (`model.enums.Caracteristica`: fuerza, agilidad, inteligencia, carisma, resistencia o suerte), inventario y condición (salud y reputación). El género y la característica son meramente descriptivos. La partida referencia dificultad, personaje, escena actual e historial, y cuenta escenas vistas, opciones elegidas, objetos recogidos y cambios de condición.
- Cada escena tiene un tipo, una lista de traducciones (`EscenaTexto` con título y descripción por `Idioma`) y una lista de opciones. Cada opción tiene un destino obligatorio, 0 o 1 efecto reutilizable asociado mediante `OpcionEfecto` y una lista de traducciones (`OpcionTexto` con descripción y ayuda por idioma). `Efecto` tiene un `nombre` descriptivo (no único) y agrupa como máximo un cambio de objeto (`EfectoObjeto`: un objeto, `RECOGER`/`USAR` y `cantidad`; si la cantidad llega a 0 se elimina la asociación del inventario), una variación de salud (`EfectoSalud`) y un cambio de reputación (`EfectoReputacion`); un mismo efecto puede compartirse entre varias opciones. `Historial` guarda `Entrada(id, Instant)` con marca de tiempo UTC para escenas vistas y opciones elegidas. `JuegoController` aplica los efectos, registra el historial y actualiza los contadores.
- Textos y ayudas: `JuegoController` recibe la partida y el idioma, selecciona un único idioma por escena con respaldo al español y lanza `TraduccionException` si falta la traducción. Muestra la ayuda en dificultad FÁCIL (ID 1) y la oculta en DIFÍCIL (ID 2); `JuegoView` solo representa lo recibido. Si tras aplicar el efecto la salud del personaje es `<= 0`, se fuerza la escena de tipo `GameOver` (localizada por `tipo_escena`, sin ID fijo); en caso contrario se sigue `Destino`. `Opcion` puede definir requisitos de objetos en el `Inventario` (`OpcionCondicionObjeto`: `Objeto` + `cantidad_minima > 0`, comprobada con `inventario.obtenerCantidad`) y de reputación exacta (`OpcionCondicionReputacion`: coincidencia por id de `Reputacion`); todas las condiciones de una opción se combinan con AND y las opciones que no las cumplen se omiten y renumeran (fin de partida si no queda ninguna visible).
- Flujo jugable y menús: "Nueva partida" recoge dificultad, nombre, género y característica y crea un personaje con salud 100 y reputación NORMAL (valores iniciales provisionales) y una partida en memoria a partir del catálogo de `PartidaService`. `JuegoController` devuelve `PAUSA`, `FIN` o `SALIR`, y la pausa se solicita escribiendo `P` y Enter en el prompt de opciones. El menú de pausa permite reanudar la misma partida (sin contar dos veces la escena), guardar (pendiente), abrir configuración o abandonar y volver al menú principal (interpretación de "Salir"). `ConfiguracionService` mantiene en memoria el idioma y la dificultad por defecto (ES y FÁCIL); el menú de configuración solo cambia el idioma. El menú de carga enumera los archivos `partidas/*.sav` sin cargarlos todavía.

### Fase 2.5 — Créditos (XML)
- Créditos leídos de `src/main/resources/creditos.xml` con JDOM2 (`CreditosXMLParser`, `CreditosService`, `CreditosController`, `CreditosView`); opción 4 del menú finalizada.

### Preparación de SQLite (sin integración en arranque)
- Preparación de SQLite: `src/main/resources/schema.sql` (21 tablas, con `PRAGMA foreign_keys = ON`), `persistence/database/DatabaseConnector` (driver `org.sqlite.JDBC` de Xerial, URL por defecto `jdbc:sqlite:persistence_journey.db`, activa `PRAGMA foreign_keys = ON` en cada conexión) y `persistence/database/DatabaseInitializer` (ejecuta el esquema). Aún no hay DAOs ni persistencia de partidas ni de configuración. La configuración de idioma mediante `configuracion.json` se gestionará con FasterXML Jackson en una fase posterior; al arrancar, si el fichero no existe se generará con los valores por defecto: dificultad FÁCIL e idioma ES (Español).

## Datos provisionales hardcodeados

Para poder probar el flujo sin persistencia, la aplicación genera datos directamente en código. **Estos datos son provisionales y deberán eliminarse (o sustituirse por la carga desde la persistencia) cuando se implementen los DAO y la persistencia de partidas y configuración:**

- `service/PartidaService.crearEscenasIniciales()`: crea en memoria los tipos de escena, los objetos (`Espada` y `Llave`), los efectos reutilizables, las nueve escenas (inicio, claro, orilla del río, cueva, ciudad, dos victorias, derrota y `GameOver`), sus 14 opciones y traducciones ES/EN. Solo `Descansar` aumenta salud; `Coger la espada` únicamente añade la espada al inventario. `Abrir el cofre` exige la llave, `Atacar al sabio` exige la espada y fija reputación `MALA`, `Hablar con el sabio` la fija `BUENA`, y las opciones de la ciudad filtran por reputación exacta (`BUENA`/`NORMAL` → Victoria, `MALA` → Derrota). Fija `ID_PARTIDA` y resuelve la escena inicial por el tipo `Inicio`.
- `controller/MenuNuevaPartidaController`: fija `ID_PERSONAJE = 1L` y `SALUD_INICIAL = 100`, y construye el personaje con una `Condicion(100, Reputacion.NORMAL)` y un `Inventario` vacío. La salud 100 y la reputación NORMAL se asignan automáticamente; no provienen de ningún almacén.
- `service/ConfiguracionService`: define las constantes `DIFICULTAD_FACIL`/`DIFICULTAD_DIFICIL` y arranca con idioma ES y dificultad FÁCIL en memoria, en lugar de leer `configuracion.json` con Jackson.

Mientras existan, estos valores permiten ejecutar "Nueva partida" sin base de datos, pero no deben considerarse el contenido definitivo ni la fuente de verdad.

## Requisitos

- OpenJDK 21 y Maven (verificado con Maven 3.8.7). El Java del sistema es un JRE, por lo que Maven compila con `-source/-target 21` en lugar de `--release`.

## Compilación y ejecución

```bash
mvn compile
mvn clean compile
java -cp "target/classes:$HOME/.m2/repository/org/jdom/jdom2/2.0.6.1/jdom2-2.0.6.1.jar:$HOME/.m2/repository/org/xerial/sqlite-jdbc/3.46.1.3/sqlite-jdbc-3.46.1.3.jar" es.dam.persistencejourney.Main
```

El menú ofrece Nueva partida, Cargar partida, Configuración, Créditos y Salir. Créditos muestra el documento XML. Nueva partida crea el personaje y arranca el juego; durante la partida se escribe `P` y Enter para abrir la pausa (reanudar, guardar —pendiente—, configuración o abandonar y volver al menú). Cargar partida lista los archivos `partidas/*.sav` y, de momento, informa de que la carga está pendiente. Configuración cambia solo el idioma de la aplicación. Guardado y carga reales quedan pendientes de las fases de persistencia.

Para completar los créditos, edita `src/main/resources/creditos.xml`; los valores `Alumno1`, `Alumno2` y `Alumno3` son marcadores provisionales.

## Estructura prevista

Paquete raíz `es.dam.persistencejourney`: `app`, `config`, `model/{entity,condition,enums}`, `view`, `controller`, `service`, `dao`, `persistence/{database,json,binary,xml}`, `exception`. Solo se crean los elementos de la fase en curso. Los tipos de escena y los idiomas se modelan como entidades; los efectos son conjuntos reutilizables de cambios sin `TipoEfecto`; `Caracteristica` y `OperacionObjeto` son enums del modelo.

## Implementaciones pendientes

### 1. Inicialización de SQLite y datos iniciales de aplicación
- [ ] **Cablear la inicialización en el arranque**: `Aplicacion` no crea `DatabaseConnector` ni ejecuta `DatabaseInitializer`; la BD no se inicializa al iniciar la aplicación.
- [ ] **Verificar que la BD se creó correctamente antes de insertar datos**: ejecutar primero `schema.sql` y comprobar que la inicialización ha ido bien (sin errores SQL, conexión válida con `PRAGMA foreign_keys = ON` y esquema disponible con las tablas esperadas) antes de realizar cualquier inserción.
- [ ] **Crear `src/main/resources/datos.sql` con datos iniciales del programa**: incluir únicamente `INSERT` de tablas `[APLICACIÓN]` (catálogo fijo, no modificable una vez cargado), según `schema.sql`: `idioma`, `dificultad`, `reputacion`, `tipo_escena`, `objeto`, `escena`, `escena_texto`, `opcion`, `opcion_texto`, `opcion_condicion_objeto`, `opcion_condicion_reputacion`, `efecto`, `opcion_efecto`, `efecto_objeto`, `efecto_salud`, `efecto_reputacion`.
- [ ] **No incluir datos de tablas `[PARTIDA]` en la siembra inicial**: `personaje`, `inventario_objeto`, `partida`, `historial_escena` e `historial_opcion` se rellenan al crear/cargar una partida, nunca como datos iniciales de aplicación.
- [ ] **Inserción mediante patrón DAO (preferencia de diseño, DAO pendiente)**: realizar la carga/inserción de datos iniciales usando DAO; definir en la implementación cómo se integra `datos.sql` con el DAO (origen de datos/lectura) sin duplicar lógica de inserción.
- [ ] **Inicialización conjunta schema + datos**: la inserción de datos iniciales forma parte de la inicialización y debe implementarse junto con la inicialización ya creada para `schema.sql` (mismo flujo, orden garantizado: esquema verificado -> datos iniciales).
- [ ] **Idempotencia de la siembra**: evitar duplicados en ejecuciones sucesivas (comprobar si los datos ya existen o estrategia equivalente compatible con PK/UNIQUE) y dejar la BD en estado consistente.
- [ ] **Validación de integridad de los datos iniciales**: comprobar FKs y coherencia del catálogo (textos ES/EN completos por escena/opción, destinos válidos, condiciones/efectos coherentes, y existencia de una única escena `Inicio` y una única `GameOver` como exige el diseño; hoy solo está indicado por comentario en SQL).

### 2. DAO y carga del catálogo desde SQLite
- [ ] **Capa DAO inexistente**: no existe paquete `dao`; faltan interfaces e implementaciones para tablas de aplicación y de partida.
- [ ] **Sustituir catálogo hardcodeado**: `PartidaService.crearEscenasIniciales()` genera en memoria tipos, objetos, efectos, escenas, opciones, traducciones y condiciones; debe sustituirse por carga desde persistencia.
- [ ] **Consultas de catálogo necesarias**: obtener escena inicial por tipo `Inicio`, escena `GameOver` por tipo, escenas/opciones/textos/condiciones/efectos y catálogos base (`idioma`, `dificultad`, `reputacion`, `tipo_escena`, `objeto`).
- [ ] **Persistencia de partidas en BD**: implementar CRUD/operaciones necesarias para `personaje`, `inventario_objeto`, `partida`, `historial_escena` e `historial_opcion`.
- [ ] **Transacciones y atomicidad**: operaciones que toquen varias tablas (siembra, guardado, carga) deben ejecutarse de forma atómica.

### 3. Guardado y carga real de partidas (`.sav`)
- [ ] **Guardar partida desde pausa**: `MenuPausaController` (opción "Guardar partida") solo muestra mensaje pendiente; no recibe servicio de guardado ni escribe fichero.
- [ ] **Cargar partida jugable**: `MenuCargarPartidaController` lista `partidas/*.sav` pero no deserializa, no valida y no devuelve una `Partida` al flujo del juego.
- [ ] **Servicio/formato de guardado**: falta `GuardadoService` y definir formato `.sav` (estructura, versión, codificación).
- [ ] **Estado completo a persistir/restaurar**: dificultad, personaje (id, nombre, género, característica), condición (salud, reputación), inventario (objetos y cantidades), escena actual, historial con `Instant` UTC y contadores (`escenasVistas`, `opcionesElegidas`, `objetosRecogidos`, `cambiosCondiciones`).
- [ ] **Reanudar partida cargada**: cargar debe permitir jugar la misma partida sin reiniciar contadores ni volver a registrar la escena actual.
- [ ] **Gestión de ficheros y errores**: crear/usar `partidas/`, gestionar nombre/colisiones/sobrescritura y errores de fichero ausente, corrupto, incompatible o sin permisos con mensaje claro.

### 4. Configuración persistente (`configuracion.json`)
- [ ] **Dependencia Jackson ausente**: `pom.xml` no incluye FasterXML Jackson.
- [ ] **Lectura/escritura JSON**: `ConfiguracionService` mantiene valores solo en memoria.
- [ ] **Generación por defecto al arrancar**: si `configuracion.json` no existe, crearlo con dificultad FÁCIL e idioma ES.
- [ ] **Configuración incompleta**: el menú solo cambia idioma; falta configurar dificultad por defecto y aplicarla al crear partida.
- [ ] **Robustez**: tratar JSON inválido, campos faltantes o valores desconocidos con fallback controlado o error claro.

### 5. Datos provisionales hardcodeados a eliminar
- [ ] **Catálogo en código**: eliminar datos de prueba embebidos en `PartidaService` cuando exista carga desde BD.
- [ ] **IDs/estado inicial fijos**: `PartidaService` fija `ID_PARTIDA = 1L`; `MenuNuevaPartidaController` fija `ID_PERSONAJE = 1L` y `SALUD_INICIAL = 100` y crea condición/inventario por defecto en código.
- [ ] **Configuración fija en memoria**: `ConfiguracionService` define dificultades/idiomas por constantes; alinearlo con configuración/BD.
- [ ] **Créditos de ejemplo**: `src/main/resources/creditos.xml` contiene marcadores (`Alumno1/2/3`).

### 6. Calidad, pruebas y distribución
- [ ] **Pruebas automatizadas**: no hay JUnit ni `src/test`; faltan pruebas unitarias e integración (modelo, controlador, inicialización BD, DAO, guardado/carga, JSON).
- [ ] **Casos de error cubiertos**: BD no creada, `schema.sql` fallido, datos iniciales inconsistentes, ausencia de `Inicio`/`GameOver`, traducciones incompletas, opciones sin visibles, `.sav` corrupto, JSON inválido.
- [ ] **Empaquetado/ejecución Maven**: falta configurar ejecución/ensamblado reproducible (actualmente depende de `-cp` manual con jars locales).
- [ ] **Documentación técnica**: documentar formato de `configuracion.json` y `.sav`, y el procedimiento de inicialización (schema verificado + datos iniciales).

## Licencia

MIT. Consulta el archivo [LICENSE](LICENSE).
