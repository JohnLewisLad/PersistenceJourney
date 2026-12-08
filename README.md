# PersistenceJourney

Novela interactiva de consola escrita en Java. Proyecto educativo: la arquitectura viene predefinida y el alumno practica, pro fases, con diferentes tipos de persitencia de datos. EL objetivo es adquirir resultados de aprendizaje del modulo de Acceso a Datos de DAM (IFC32).

## Estado actual

- Fase 1: aplicación de consola con menú principal (`view`, `controller`, `app`).
- Fase 2: modelo de dominio narrativo en `es.dam.persistencejourney.model`. Entidades: `Partida`, `Dificultad`, `Personaje`, `Escena`, `Opcion`, `Destino`, `Efecto`, `Historial`, `Inventario`, `Objeto`, `Reputacion`, `Idioma`, `EscenaTexto`, `OpcionTexto`, `TipoEscena` y `TipoEfecto`; `Condicion` está en `model.condition`. Los identificadores son `long` positivos y el inventario acumula cantidades por objeto.
- El personaje jugador tiene un identificador único, nombre, género, una característica predominante (`model.enums.Caracteristica`: fuerza, agilidad, inteligencia, carisma, resistencia o suerte), inventario y condición (salud y reputación). El género y la característica son meramente descriptivos. La partida referencia dificultad, personaje, escena actual e historial, y cuenta escenas vistas, opciones elegidas, objetos recogidos y cambios de condición.
- Cada escena tiene un tipo, una lista de traducciones (`EscenaTexto` con título y descripción por `Idioma`) y una lista de opciones. Cada opción tiene un destino obligatorio, una lista de efectos y una lista de traducciones (`OpcionTexto` con descripción y ayuda por idioma). `JuegoController` aplica los efectos, registra el historial y actualiza los contadores.
- Fase 2.5: créditos leídos de `src/main/resources/creditos.xml` con JDOM2 (`CreditosXMLParser`, `CreditosService`, `CreditosController`, `CreditosView`); opción 4 del menú finalizada.
- Textos y ayudas: `JuegoController` recibe la partida y el idioma, selecciona un único idioma por escena con respaldo al español y lanza `TraduccionException` si falta la traducción. Muestra la ayuda en dificultad FÁCIL (ID 1) y la oculta en DIFÍCIL (ID 2); `JuegoView` solo representa lo recibido. Quedan pendientes los controles de disponibilidad de opciones y destino alternativo según condición e inventario: de momento se muestran todas las opciones y se sigue `Destino`.
- Aún no hay base de datos, DAO ni persistencia de partidas. La configuración de idioma mediante `configuracion.json` se gestionará con FasterXML Jackson en una fase posterior; al arrancar, si el fichero no existe se generará con los valores por defecto: dificultad FÁCIL e idioma ES (Español).

## Requisitos

- OpenJDK 21 y Maven (verificado con Maven 3.8.7). El Java del sistema es un JRE, por lo que Maven compila con `-source/-target 21` en lugar de `--release`.

## Compilación y ejecución

```bash
mvn compile
mvn clean compile
java -cp "target/classes:$HOME/.m2/repository/org/jdom/jdom2/2.0.6.1/jdom2-2.0.6.1.jar" es.dam.persistencejourney.Main
```

El menú ofrece Nueva partida, Cargar partida, Configuración, Créditos y Salir. Créditos muestra el documento XML; las opciones pendientes (Nueva partida, Cargar partida y Configuración) muestran un mensaje informativo y regresan al menú. El flujo de juego (`JuegoController` y `JuegoView`) ya existe y recibe partida, catálogo de escenas e idioma, pero todavía no está conectado a "Nueva partida".

Para completar los créditos, edita `src/main/resources/creditos.xml`; los valores `Alumno1`, `Alumno2` y `Alumno3` son marcadores provisionales.

## Estructura prevista

Paquete raíz `es.dam.persistencejourney`: `app`, `config`, `model/{entity,condition,enums}`, `view`, `controller`, `service`, `dao`, `persistence/{database,json,binary,xml}`, `exception`. Solo se crean los elementos de la fase en curso. Los tipos de escena y de efecto y los idiomas se modelan como entidades; `Caracteristica` es el único enum del modelo.

## Licencia

MIT. Consulta el archivo [LICENSE](LICENSE).
