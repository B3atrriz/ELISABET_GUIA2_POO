package Ejercicio3;

public class Empleado {
    private int id;
    private String nombre;
    private String puestodetrabajo;
    private double salario;

    public Empleado(int id, String nombre, String puesto, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.puestodetrabajo = puestodetrabajo;
        this.salario = salario;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPuesto() {
        return puestodetrabajo;
    }

    public void setPuesto(String puesto) {
        this.puestodetrabajo = puesto;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                "\nNombre: " + nombre +
                "\nPuesto: " + puestodetrabajo +
                "\nSalario: $" + salario + "\n";
    }
}
