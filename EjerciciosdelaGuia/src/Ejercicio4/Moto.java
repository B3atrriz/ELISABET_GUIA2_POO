package Ejercicio4;

public class Moto extends Vehiculo {
    private int cilindraje;

    public Moto(String marca, String modelo, int año, int cilindraje) {
        super(marca, modelo, año);
        this.cilindraje = cilindraje;
    }

    public int getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(int cilindraje) {
        this.cilindraje = cilindraje;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nTipo: Moto" +
                "\nCilindraje: " + cilindraje + "cc\n";
    }
}
