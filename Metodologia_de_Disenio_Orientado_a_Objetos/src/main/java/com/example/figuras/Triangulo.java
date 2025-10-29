package com.example.figuras;

/**
 * Clase que representa un triángulo.
 * Implementa la interfaz Figura.
 */
public class Triangulo implements Figura {
    private double lado1, lado2, lado3;

    /**
     * Constructor del triángulo.
     * @param lado1 Primer lado
     * @param lado2 Segundo lado
     * @param lado3 Tercer lado
     */
    public Triangulo(double lado1, double lado2, double lado3) {
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    /**
     * Calcula el área del triángulo usando la fórmula de Herón.
     */
    @Override
    public double calcularArea() {
        double s = (lado1 + lado2 + lado3) / 2;
        return Math.sqrt(s * (s - lado1) * (s - lado2) * (s - lado3));
    }

    /**
     * Calcula el perímetro del triángulo.
     */
    @Override
    public double calcularPerimetro() {
        return lado1 + lado2 + lado3;
    }

    /**
     * Representación en cadena del objeto.
     */
    @Override
    public String toString() {
        return "Triángulo [lados=" + lado1 + ", " + lado2 + ", " + lado3 + "]";
    }

    // Getters y Setters
    public double getLado1() {
        return lado1;
    }

    public void setLado1(double lado1) {
        this.lado1 = lado1;
    }

    public double getLado2() {
        return lado2;
    }

    public void setLado2(double lado2) {
        this.lado2 = lado2;
    }

    public double getLado3() {
        return lado3;
    }

    public void setLado3(double lado3) {
        this.lado3 = lado3;
    }
}

/**
 *POO aplicadas aquí:
 * - Encapsulamiento → lado1, lado2, lado3 privados
 * - Getter/Setter → Acceso controlado
 * - Abstracción y polimorfismo → Implementa Figura
 * - Herencia conceptual → Al implementar Figura, "hereda" la obligación de definir los métodos.
 */

