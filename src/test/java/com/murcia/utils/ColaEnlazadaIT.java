package com.murcia.utils;

/*import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;*/

/**
 *
 * @author hmurc
 */
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas de integración para la clase ColaEnlazada.
 * Se fundamenta en la verificación de la integridad de la estructura FIFO.
 */
public class ColaEnlazadaIT {

    private ColaEnlazada<Integer> instance;

    @BeforeEach
    public void setUp() {
        // Inicialización de una instancia limpia antes de cada prueba
        instance = new ColaEnlazada<>();
    }

    /**
     * Test del método clone.
     * Verifica que se realice una copia profunda de la estructura y los datos.
     */
    @Test
    @DisplayName("Debe clonar correctamente la cola manteniendo el orden")
    public void testClone() {
        System.out.println("Ejecutando: clone");
        instance.encolar(10);
        instance.encolar(20);
        
        ColaEnlazada<Integer> result = (ColaEnlazada<Integer>) instance.clone();
        
        assertAll("Verificación de clonación",
            () -> assertNotSame(instance, result, "La instancia clonada no debe ser la misma referencia"),
            () -> assertEquals(instance.size(), result.size(), "El tamaño debe ser idéntico"),
            () -> assertEquals(instance.toString(), result.toString(), "El contenido y orden deben coincidir")
        );
    }

    /**
     * Test del método encolar.
     * Evalúa la inserción de elementos y el crecimiento del tamaño.
     */
    @Test
    @DisplayName("Debe añadir elementos al final de la cola")
    public void testEncolar() {
        System.out.println("Ejecutando: encolar");
        Integer elemento = 100;
        
        instance.encolar(elemento);
        
        assertAll("Propiedades tras encolar",
            () -> assertEquals(1, instance.size(), "El tamaño debe aumentar a 1"),
            () -> assertEquals(elemento, instance.getFirst(), "El primer elemento debe ser el insertado")
        );
        
        instance.encolar(200);
        assertEquals(200, instance.getLast(), "El nuevo elemento debe quedar al final (Last)");
    }

    /**
     * Test del método desencolar.
     * Valida la extracción del elemento frontal y el manejo de colas vacías.
     */
    @Test
    @DisplayName("Debe extraer el primer elemento insertado (FIFO)")
    public void testDesencolar() {
        System.out.println("Ejecutando: desencolar");
        
        // Caso 1: Cola vacía
        assertNull(instance.desencolar(), "Desencolar una cola vacía debe retornar null");

        // Caso 2: Flujo normal
        instance.encolar(1);
        instance.encolar(2);
        instance.encolar(3);
        
        Integer result = instance.desencolar();
        
        assertAll("Validación de extracción FIFO",
            () -> assertEquals(1, result, "Debe retornar el primer elemento (1)"),
            () -> assertEquals(2, instance.size(), "El tamaño debe disminuir"),
            () -> assertEquals(2, instance.getFirst(), "El nuevo frente debe ser el elemento 2")
        );
    }

    /**
     * Test de integridad de la estructura de datos.
     * Verifica que múltiples operaciones mantengan la cohesión.
     */
    @Test
    @DisplayName("Verificación de comportamiento integral")
    public void testIntegridad() {
        instance.encolar(50);
        instance.encolar(60);
        instance.desencolar();
        instance.encolar(70);
        
        String expected = "[60, 70]";
        assertEquals(expected, instance.toString(), "La representación textual debe reflejar el estado actual");
    }
}