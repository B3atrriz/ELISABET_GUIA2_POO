package Ejercicio5;

public class Reservaa {
    private String nombreCliente;
    private Peliculaaa pelicula;
    private int numeroAsientos;

    public Reservaa(String nombreCliente, Peliculaaa pelicula, int numeroAsientos) {
        this.nombreCliente = nombreCliente;
        this.pelicula = pelicula;
        this.numeroAsientos = numeroAsientos;
    }

    // Getters y Setters
    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public Peliculaaa getPeliculaaa() {
        return pelicula;
    }

    public void setPeliculaaa(Peliculaaa pelicula) {
        this.pelicula = pelicula;
    }

    public int getNumeroAsientos() {
        return numeroAsientos;
    }

    public void setNumeroAsientos(int numeroAsientos) {
        this.numeroAsientos = numeroAsientos;
    }

    @Override
    public String toString() {
        return "Cliente: " + nombreCliente +
                "\nPelícula a ver: " + pelicula.getTitulo() +
                "\nAsientos reservados: " + numeroAsientos + "\n";
    }
}
