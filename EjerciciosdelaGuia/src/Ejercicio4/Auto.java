package Ejercicio4;

public class Auto extends Vehiculo {
    private int numerodePuertas;
    public Auto(String marca, String modelo, int año, int numeroPuertas) {
        super(marca, modelo, año);
        this.numerodePuertas = numeroPuertas;
    }

    public int getNumeroPuertas() {
        return numerodePuertas;
    }

    public void setNumeroPuertas(int numeroPuertas) {
        this.numerodePuertas = numeroPuertas;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nTipo: Auto" +
                "\nNúmero de puertas: " + numerodePuertas + "\n";
    }
}
