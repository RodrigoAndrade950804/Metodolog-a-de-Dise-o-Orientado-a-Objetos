package com.example.figuras;

/**
 * Interfaz que representa una figura geométrica.
 *
 * Aplicación POO:
 * - Abstracción: Define los métodos esenciales de toda figura (calcularArea, calcularPerimetro)
 *   sin preocuparse de la implementación concreta.
 */
public interface Figura {

    /**
     * Calcula el área de la figura.
     */
    double calcularArea();

    /**
     * Calcula el perímetro de la figura.
     */
    double calcularPerimetro();
}

/**
 * POO aplicadas aquí:
 * - Abstracción → Se define qué hace una figura, no cómo.
 * - Polimorfismo → Cualquier clase que implemente Figura puede usarse indistintamente.
 */