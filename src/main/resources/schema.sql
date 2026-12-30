PRAGMA foreign_keys = ON;

-- Leyenda:
--   [APLICACIÓN] = Datos propios de la aplicación. Catálogo de elementos disponibles: Se inicializan una vez y NO se vuelven a modificar.
--   [PARTIDA]    = Datos de la partida. Se inicializan siempre al empezar una partida o al cargar una partida guardada.

-- [APLICACIÓN] Idiomas disponibles en los textos de la aplicación.
CREATE TABLE IF NOT EXISTS idioma (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    codigo TEXT NOT NULL UNIQUE,
    nombre TEXT NOT NULL
);

-- [APLICACIÓN] Niveles de dificultad disponibles (FÁCIL, DIFÍCIL, etc.).
CREATE TABLE IF NOT EXISTS dificultad (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL UNIQUE
);

-- [APLICACIÓN] Niveles de reputación disponibles (fijos); la reputación que cambia en cada partida se guarda en PERSONAJE.reputacion_id.
CREATE TABLE IF NOT EXISTS reputacion (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL UNIQUE
);

-- [APLICACIÓN] Catálogo de tipos de escenas (Inicio, Narrativa, Victoria (fin deseado), Derrota (fin no deseado alcanzado por una opción) y GameOver (fin por salud <= 0), etc.). Derrota y GameOver son tipos distintos.
-- ¡OJO! Se debe registrarse UNA UNICA escena tipo "Inicio" Y UNA UNICA escena tipo "GameOver".
CREATE TABLE IF NOT EXISTS tipo_escena (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL UNIQUE
);

-- [APLICACIÓN] Objetos definidos en la aplicación, independientes de cualquier partida. (Siempre estarán, como las escenas y las opciones)
CREATE TABLE IF NOT EXISTS objeto (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    descripcion TEXT NOT NULL
);

-- [PARTIDA] Personaje de la partida: se crea al empezar y se restaura al cargar; incluye su CONDICIÓN actual (salud y reputación) y características.
CREATE TABLE IF NOT EXISTS personaje (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    genero TEXT NOT NULL,
    caracteristica_predominante TEXT NOT NULL,
    salud INTEGER NOT NULL,
    reputacion_id INTEGER NOT NULL,
    FOREIGN KEY (reputacion_id) REFERENCES reputacion(id)
);

-- [PARTIDA] Inventario del personaje de la partida (objetos y cantidades).
CREATE TABLE IF NOT EXISTS inventario_objeto (
    personaje_id INTEGER NOT NULL,
    objeto_id INTEGER NOT NULL,
    cantidad INTEGER NOT NULL,
    PRIMARY KEY (personaje_id, objeto_id),
    FOREIGN KEY (personaje_id) REFERENCES personaje(id),
    FOREIGN KEY (objeto_id) REFERENCES objeto(id)
);

-- [APLICACIÓN] Escenas del juego; no se modifican una vez inicializadas. Debe existir una única escena de tipo Inicio (primera de cada partida) y una única de tipo GameOver (a la que se va cuando la salud llega a 0); pueden existir varias de tipo Derrota, alcanzadas por opciones.
CREATE TABLE IF NOT EXISTS escena (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    tipo_escena_id INTEGER NOT NULL,
    FOREIGN KEY (tipo_escena_id) REFERENCES tipo_escena(id)
);

-- [APLICACIÓN] Textos por idioma de las escenas del juego. Separado de la tabla ESCENA porque una misma escena puede tener diferentes textos (según el idioma).
CREATE TABLE IF NOT EXISTS escena_texto (
    escena_id INTEGER NOT NULL,
    idioma_id INTEGER NOT NULL,
    titulo TEXT NOT NULL,
    descripcion TEXT NOT NULL,
    PRIMARY KEY (escena_id, idioma_id),
    FOREIGN KEY (escena_id) REFERENCES escena(id),
    FOREIGN KEY (idioma_id) REFERENCES idioma(id)
);

-- [APLICACIÓN] Opciones de cada escena del juego; id_escena_destino apunta a la escena de destino definida en la aplicación. Puede no ser la que se cargue; todas las condiciones del PERSONAJE (inventario y reputación) deben cumplirse antes de mostrar la opción.
CREATE TABLE IF NOT EXISTS opcion (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    escena_id INTEGER NOT NULL,
    id_escena_destino INTEGER NOT NULL,
    FOREIGN KEY (escena_id) REFERENCES escena(id),
    FOREIGN KEY (id_escena_destino) REFERENCES escena(id)
);

-- [APLICACIÓN] Textos y ayudas por idioma de las opciones. Separado de la tabla OPCION porque una misma opción puede tener diferentes textos (según el idioma).
CREATE TABLE IF NOT EXISTS opcion_texto (
    opcion_id INTEGER NOT NULL,
    idioma_id INTEGER NOT NULL,
    descripcion TEXT NOT NULL,
    ayuda TEXT NOT NULL,
    PRIMARY KEY (opcion_id, idioma_id),
    FOREIGN KEY (opcion_id) REFERENCES opcion(id),
    FOREIGN KEY (idioma_id) REFERENCES idioma(id)
);

-- [APLICACIÓN] Requisitos de objetos presentes en el inventario del jugador para que una opción esté disponible; todas las condiciones de la opción se combinan con AND.
CREATE TABLE IF NOT EXISTS opcion_condicion_objeto (
    opcion_id INTEGER NOT NULL,
    objeto_id INTEGER NOT NULL,
    cantidad_minima INTEGER NOT NULL CHECK (cantidad_minima > 0),
    PRIMARY KEY (opcion_id, objeto_id),
    FOREIGN KEY (opcion_id) REFERENCES opcion(id),
    FOREIGN KEY (objeto_id) REFERENCES objeto(id)
);

-- [APLICACIÓN] Requisito de reputación exacta del jugador para que una opción esté disponible (0 o 1 por opción; AND con el resto de condiciones).
CREATE TABLE IF NOT EXISTS opcion_condicion_reputacion (
    opcion_id INTEGER PRIMARY KEY,
    id_reputacion INTEGER NOT NULL,
    FOREIGN KEY (opcion_id) REFERENCES opcion(id),
    FOREIGN KEY (id_reputacion) REFERENCES reputacion(id)
);

-- [APLICACIÓN] Conjunto reutilizable de cambios (inventario, salud y reputación), con nombre descriptivo; no depende de ninguna opción concreta.
CREATE TABLE IF NOT EXISTS efecto (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL
);

-- [APLICACIÓN] Asociación entre una opción y su efecto: cada opción tiene 0 o 1 efecto, y un mismo efecto puede compartirse entre varias opciones.
CREATE TABLE IF NOT EXISTS opcion_efecto (
    opcion_id INTEGER PRIMARY KEY,
    efecto_id INTEGER NOT NULL,
    FOREIGN KEY (opcion_id) REFERENCES opcion(id),
    FOREIGN KEY (efecto_id) REFERENCES efecto(id)
);

-- [APLICACIÓN] Cambio de inventario de un efecto: un único objeto por efecto, cuya cantidad varía según RECOGER o USAR.
CREATE TABLE IF NOT EXISTS efecto_objeto (
    efecto_id INTEGER PRIMARY KEY,
    objeto_id INTEGER NOT NULL,
    operacion TEXT NOT NULL CHECK (operacion IN ('RECOGER', 'USAR')),
    cantidad INTEGER NOT NULL CHECK (cantidad > 0),
    FOREIGN KEY (efecto_id) REFERENCES efecto(id),
    FOREIGN KEY (objeto_id) REFERENCES objeto(id)
);

-- [APLICACIÓN] Variación de salud de un efecto (positiva o negativa). Como máximo una por efecto.
CREATE TABLE IF NOT EXISTS efecto_salud (
    efecto_id INTEGER PRIMARY KEY,
    variacion INTEGER NOT NULL,
    FOREIGN KEY (efecto_id) REFERENCES efecto(id)
);

-- [APLICACIÓN] Cambio de reputación de un efecto, referenciando el nivel correspondiente. Como máximo uno por efecto.
CREATE TABLE IF NOT EXISTS efecto_reputacion (
    efecto_id INTEGER PRIMARY KEY,
    id_reputacion INTEGER NOT NULL,
    FOREIGN KEY (efecto_id) REFERENCES efecto(id),
    FOREIGN KEY (id_reputacion) REFERENCES reputacion(id)
);

-- [PARTIDA] Partida en curso o cargada: referencia su escena actual y mantiene sus contadores.
CREATE TABLE IF NOT EXISTS partida (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    dificultad_id INTEGER NOT NULL,
    personaje_id INTEGER NOT NULL,
    id_escena_actual INTEGER NOT NULL,
    escenas_vistas INTEGER NOT NULL DEFAULT 0,
    opciones_elegidas INTEGER NOT NULL DEFAULT 0,
    objetos_recogidos INTEGER NOT NULL DEFAULT 0,
    cambios_condiciones INTEGER NOT NULL DEFAULT 0,
    FOREIGN KEY (dificultad_id) REFERENCES dificultad(id),
    FOREIGN KEY (personaje_id) REFERENCES personaje(id),
    FOREIGN KEY (id_escena_actual) REFERENCES escena(id)
);

-- [PARTIDA] Historial de escenas visitadas en la partida, con marca de tiempo UTC.
CREATE TABLE IF NOT EXISTS historial_escena (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    partida_id INTEGER NOT NULL,
    escena_id INTEGER NOT NULL,
    fecha_hora TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%fZ', 'now')),
    FOREIGN KEY (partida_id) REFERENCES partida(id),
    FOREIGN KEY (escena_id) REFERENCES escena(id)
);

-- [PARTIDA] Historial de opciones elegidas en la partida, con marca de tiempo UTC.
CREATE TABLE IF NOT EXISTS historial_opcion (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    partida_id INTEGER NOT NULL,
    opcion_id INTEGER NOT NULL,
    fecha_hora TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%fZ', 'now')),
    FOREIGN KEY (partida_id) REFERENCES partida(id),
    FOREIGN KEY (opcion_id) REFERENCES opcion(id)
);
