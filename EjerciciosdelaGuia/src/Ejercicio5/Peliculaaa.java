package Ejercicio5;

public class Peliculaaa {
    private String codigo;
    private String titulo;
    private String genero;
    private int duracion; // en minutos

    public Peliculaaa(String codigo, String titulo, String genero, int duracion) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
    }

    // Getters y Setters
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    @Override
    public String toString() {
        return "Código de la peli: " + codigo +
                "\nTítulo de la peli: " + titulo +
                "\nGénero: " + genero +
                "\nDuración: " + duracion + " minutos\n";
    }
}
