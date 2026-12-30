package es.dam.persistencejourney.model.enums;

/**
 * Operación realizada sobre el inventario, asociado a un objeto, como resultado de un EFECTO.
 * RECOGER - AÑADE una cantidad (por determinar) de un objeto al inventario
 * USAR - REDUCE una cantidad (por determinar) de un objeto al inventario. Normalmente irá asociado a otro efecto (ej. USAR Pocion recupera SALUD)
 * 
 * RECORDATORIO: La presencia de un ojeto en el inventario puede ser suficiente para determinar opciones especificas (ej. Espada en inventario). 
 * ¡¡¡OJO!!! ESTO QUIERE DECIR: no es necesario aplicar un efecto "USAR" si el objeto no se descarta del inventario.
 */
public enum OperacionObjeto {
    RECOGER,
    USAR
}
