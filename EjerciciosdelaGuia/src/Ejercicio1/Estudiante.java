package Ejercicio1;

public class Estudiante {
        private String nombreeCompleto;
        private String carnet;
        private String carrera;
        private double[] notas;

        public Estudiante(String nombreCompleto, String carnet, String carrera, double[] notas) {
            this.nombreeCompleto = nombreCompleto;
            this.carnet = carnet;
            this.carrera = carrera;
            this.notas = notas;
        }

        // Getters y Setters
        public String getNombreCompleto() {
            return nombreeCompleto;
        }

        public void setNombreCompleto(String nombreCompleto) {
            this.nombreeCompleto = nombreCompleto;
        }

        public String getCarnet() {
            return carnet;
        }

        public void setCarnet(String carnet) {
            this.carnet = carnet;
        }

        public String getCarrera() {
            return carrera;
        }

        public void setCarrera(String carrera) {
            this.carrera = carrera;
        }

        public double[] getNotas() {
            return notas;
        }

        public void setNotas(double[] notas) {
            this.notas = notas;
        }



        public double promediooooo() {
            double suma = 0;
            for (double nota : notas) {
                suma += nota;
            }
            return suma / notas.length;
        }

        // Método para determinar si aprueba
        public boolean aprobasteonelespasteles() {
            return promediooooo() >= 6.0;
        }

    @Override
    public String toString() {
        return "Estudiante: " + nombreeCompleto +
                "\nCarnet: " + carnet +
                "\nCarrera: " + carrera +
                "\nNotas: " + java.util.Arrays.toString(notas) +
                "\nPromedio: " + String.format("%.2f", promediooooo()) +
                "\nEstado: " + (aprobasteonelespasteles() ? "Aprobado :D" : "Reprobado :C") + "\n";
    }
    }

