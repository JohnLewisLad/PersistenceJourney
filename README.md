# PersistenceJourney

Novela interactiva de consola escrita en Java. Proyecto educativo: la arquitectura viene predefinida y el alumno practica, pro fases, con diferentes tipos de persitencia de datos. EL objetivo es adquirir resultados de aprendizaje del modulo de Acceso a Datos de DAM (IFC32).

## Estado actual

- Fase 1: aplicación de consola con menú principal (`view`, `controller`, `app`).
- Fase 2: modelo de dominio narrativo en `es.dam.persistencejourney.model.entity` (`Partida`, `Escena`, `Opcion`, `Personaje`, `Objeto`, `Inventario`). Los identificadores son `long` positivos y el inventario acumula cantidades por objeto.
- Aún no hay persistencia, servicios, DAO, condiciones ni efectos.

## Requisitos

- OpenJDK 21 y Maven (verificado con Maven 3.8.7). El Java del sistema es un JRE, por lo que Maven compila con `-source/-target 21` en lugar de `--release`.

## Compilación y ejecución

```bash
mvn compile
mvn clean compile
java -cp target/classes es.dam.persistencejourney.Main
```

El menú ofrece Nueva partida, Cargar partida, Configuración, Créditos y Salir. Las opciones todavía no implementadas muestran un mensaje informativo y regresan al menú.

## Estructura prevista

Paquete raíz `es.dam.persistencejourney`: `app`, `config`, `model/{entity,condition,enums}`, `view`, `controller`, `service`, `dao`, `persistence/{database,json,binary,xml}`, `exception`. Solo se crean los elementos de la fase en curso.

## Licencia

MIT. Consulta el archivo [LICENSE](LICENSE).
