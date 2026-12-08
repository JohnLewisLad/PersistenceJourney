# AGENTS.md

Proyecto Java de consola `es.dam:persistencejourney`: Maven + OpenJDK 21 (verificar con `mvn -version`; compilar con `mvn compile` o `mvn clean compile`).

- El Java 21 del sistema es solo JRE (sin `javac` ni `lib/ct.sym`): se compila con `-source/-target 21`; `--release` falla con `release version 21 not supported`. No instalar software ni cambiar la configuración del sistema sin autorización.

- En `pom.xml`, `xsi:schemaLocation` usa `http://maven.apache.org/xsd/maven-4.0.0.xsd`: con `https` el IDE intenta descargar el XSD y marca `cannot find declaration of element project` si las descargas están desactivadas.
- El usuario define la arquitectura y su documento de diseño es la referencia: paquete raíz `es.dam.persistencejourney`, con `app`, `config`, `model/{entity,condition,enums}`, `view`, `controller`, `service`, `dao`, `persistence/{database,json,binary,xml}`, `exception`. Crear solo los elementos de la fase en curso; no adelantar fases ni inventar clases o dependencias. Ante una duda de diseño, preguntar.
- Toda entrada/salida de consola va por `view/Consola`; no instanciar `Scanner` en otras clases. La vista solo muestra y lee, el controlador decide y `app` compone.
- Fase 1 implementada: `Main`, `app/Aplicacion`, `view/Consola`, `view/MenuPrincipalView`, `controller/MenuPrincipalController`.
- Fase 2 implementada y modelo corregido: entidades en `model/entity` (`Partida`, `Escena`, `Opcion`, `Personaje`, `Objeto`, `Inventario`, `Dificultad`, `Reputacion`, `TipoEscena`, `TipoEfecto`, `Destino`, `Efecto`, `Historial`) y `model/condition/Condicion`. IDs `long` positivos sin generación automática; `Personaje` es el jugador (id único, nombre, género, característica predominante, inventario y condición); `Partida` referencia dificultad, personaje, escena actual e historial y lleva contadores; no hay eventos; los tipos de escena/efecto son entidades y `model/enums/Caracteristica` es el único enum del modelo. El modelo no depende de la UI ni de persistencia.
- Fase 2.5: créditos en `src/main/resources/creditos.xml` con JDOM2: `persistence/xml/CreditosXMLParser`, `service/CreditosService`, `controller/CreditosController`, `view/CreditosView` y `exception/CreditosException`. La opción 4 del menú ya no está pendiente.
- Única dependencia: JDOM2 2.0.6.1 para los créditos; JUnit, Jackson y el driver JDBC se añadirán cuando se soliciten. Sin pruebas aún.
- Español en comentarios y explicaciones.
