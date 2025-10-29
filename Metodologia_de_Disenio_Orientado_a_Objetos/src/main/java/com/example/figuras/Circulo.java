package com.example.figuras;

/**
 * Clase que representa un círculo.
 * Implementa la interfaz Figura.
 *
 * Aplicación POO:
 * - Encapsulamiento: atributo privado 'radio' protegido mediante getter/setter.
 * - Herencia / Polimorfismo: implementa la interfaz Figura.
 */
public class Circulo implements Figura {

    // Atributo POO: Encapsulado
    private double radio;

    /**
     * Constructor: Inicializa el atributo radio.
     */
    public Circulo(double radio) {
        this.radio = radio;
    }

    /**
     * Calcula el área del círculo.
     */
    @Override
    public double calcularArea() {
        return Math.PI * Math.pow(radio, 2);
    }

    /**
     * Calcula el perímetro del círculo.
     */
    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

    /**
     * Representación en cadena del objeto.
     */
    @Override
    public String toString() {
        return "Círculo [radio=" + radio + "]";
    }

    // Getter y Setter (POO: encapsulamiento)
    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        if (radio > 0) { // Validación opcional
            this.radio = radio;
        }
    }
}

/**
 * POO aplicadas aquí:
 * - Atributo privado → Encapsulamiento
 * - Métodos getter/setter → Acceso seguro a los atributos
 * - Polimorfismo → Puede ser tratado como Figura
 * - Abstracción → Calcula área/perímetro de manera específica para círculos.
 */