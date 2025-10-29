package com.example.figuras;

/**
 * Clase que representa un rectángulo.
 * Implementa la interfaz Figura.
 */
public class Rectangulo implements Figura {
    private double base;
    private double altura;

    /**
     * Constructor del rectángulo.
     * @param base Base del rectángulo
     * @param altura Altura del rectángulo
     */
    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    /**
     * Calcula el área del rectángulo.
     * Fórmula: base * altura
     */
    @Override
    public double calcularArea() {
        return base * altura;
    }

    /**
     * Calcula el perímetro del rectángulo.
     * Fórmula: 2 * (base + altura)
     */
    @Override
    public double calcularPerimetro() {
        return 2 * (base + altura);
    }

    /**
     * Representación en cadena del objeto.
     */
    @Override
    public String toString() {
        return "Rectángulo [base=" + base + ", altura=" + altura + "]";
    }

    // Getters y Setters
    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
}

/**
 *POO aplicadas aquí:
 * - Encapsulamiento → base y altura privados
 * - Getter/Setter → Acceso controlado
 * - Polimorfismo y abstracción → Implementa Figura
 */
