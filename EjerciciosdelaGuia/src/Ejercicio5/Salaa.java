package Ejercicio5;

public class Salaa {
    private int numeroSala;
    private int capacidadTotal;
    private int capacidadDisponible;

    public Salaa(int numeroSala, int capacidadTotal) {
        this.numeroSala = numeroSala;
        this.capacidadTotal = capacidadTotal;
        this.capacidadDisponible = capacidadTotal;
    }

    // Getters y Setters
    public int getNumeroSala() {
        return numeroSala;
    }

    public void setNumeroSala(int numeroSala) {
        this.numeroSala = numeroSala;
    }

    public int getCapacidadTotal() {
        return capacidadTotal;
    }

    public void setCapacidadTotal(int capacidadTotal) {
        this.capacidadTotal = capacidadTotal;
    }

    public int getCapacidadDisponible() {
        return capacidadDisponible;
    }

    public void setCapacidadDisponible(int capacidadDisponible) {
        this.capacidadDisponible = capacidadDisponible;
    }

    // Método para reservar asientos
    public boolean reservarAsientos(int cantidad) {
        if (cantidad <= capacidadDisponible) {
            capacidadDisponible -= cantidad;
            return true;
        }
        return false;
    }

    // Método para cancelar reserva
    public void cancelarReserva(int cantidad) {
        capacidadDisponible += cantidad;
        if (capacidadDisponible > capacidadTotal) {
            capacidadDisponible = capacidadTotal;
        }
    }

    @Override
    public String toString() {
        return "Sala: " + numeroSala +
                "\nCapacidad Total de personas: " + capacidadTotal +
                "\nCapacidad Disponible: " + capacidadDisponible + "\n";
    }
}
