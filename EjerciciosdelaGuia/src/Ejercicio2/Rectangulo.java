package Ejercicio2;

public class Rectangulo {
    private double base;
    private double altura;

    // Constructor para rectángulo
    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    // Constructor  cuadrado
    public Rectangulo(double lado) {
        this.base = lado;
        this.altura = lado;
    }

    // Metodo para calcular área
    public double calcularArea() {
        return base * altura;
    }

    // Metodo para calcular perímetro
    public double calcularPerimetro() {
        return 2 * (base + altura);
    }

    @Override
    public String toString() {
        return "Figura: " + (base == altura ? "Cuadrado" : "Rectángulo") +
                "\nBase: " + base +
                "\nAltura: " + altura +
                "\nÁrea: " + calcularArea() +
                "\nPerímetro: " + calcularPerimetro() + "\n";
    }
}
