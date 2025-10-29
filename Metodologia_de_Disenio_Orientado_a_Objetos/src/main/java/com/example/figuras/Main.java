package com.example.figuras;

/**
 * Clase principal para probar el comportamiento de las figuras geométricas.
 * Muestra polimorfismo al almacenar distintas figuras en un arreglo.
 */
public class Main {
    public static void main(String[] args) {

        // Crear figuras
        Figura c = new Circulo(5);
        Figura r = new Rectangulo(4, 6);
        Figura t = new Triangulo(3, 4, 5);

        // Arreglo de figuras
        Figura[] figuras = {c, r, t};

        // Mostrar área y perímetro de cada figura
        for (Figura f : figuras) {
            System.out.println(f);
            System.out.println("Área: " + f.calcularArea());
            System.out.println("Perímetro: " + f.calcularPerimetro());
            System.out.println("---------------------------");
        }
    }

}

/**
 * POO aplicadas aquí:
 * - Polimorfismo → Todas las clases (Circulo, Rectangulo, Triangulo) son tratadas como Figura.
 * - Abstracción → No importa cómo se calcula área/perímetro, el código funciona igual para todas.
 * - Encapsulamiento → Se usa toString, getters/setters si fuera necesario.
 */
