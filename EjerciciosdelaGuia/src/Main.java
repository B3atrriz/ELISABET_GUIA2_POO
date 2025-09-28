//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
import javax.swing.JOptionPane;
import Ejercicio1.Estudiante;
import Ejercicio2.Rectangulo;
import Ejercicio3.Empleado;
import Ejercicio4.Auto;
import Ejercicio4.Moto;
import Ejercicio4.Vehiculo;
import Ejercicio5.Peliculaaa;
import Ejercicio5.Reservaa;
import Ejercicio5.Salaa;

public class Main {
    private static ArrayList<Empleado> empleados = new ArrayList<>();
    private static ArrayList<Peliculaaa> peliculas = new ArrayList<>();
    private static ArrayList<Salaa> salas = new ArrayList<>();
    private static ArrayList<Reservaa> reservas = new ArrayList<>();

    public static void main(String[] args) {
        int opcion;
        do {
            String menu = "SISTEMA INTEGRADO\n" +
                    "1. Ejercicio 1 - Estudiantes\n" +
                    "2. Ejercicio 2 - Rectángulos\n" +
                    "3. Ejercicio 3 - Gestión de Empleados\n" +
                    "4. Ejercicio 4 - Vehículos\n" +
                    "5. Ejercicio 5 - Reservas de Cine\n" +
                    "0. Salir\n" +
                    "Seleccione una opción:";

            opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));

            switch (opcion) {
                case 1:
                    ejercicio1();
                    break;
                case 2:
                    ejercicio2();
                    break;
                case 3:
                    ejercicio3();
                    break;
                case 4:
                    ejercicio4();
                    break;
                case 5:
                    ejercicio5();
                    break;
                case 0:
                    JOptionPane.showMessageDialog(null, "¡Hasta pronto!");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida");
            }
        } while (opcion != 0);
    }

    private static void ejercicio1() {
        ArrayList<Estudiante> estudiantes = new ArrayList<>();

        // Crear estudiantes
        estudiantes.add(new Estudiante("Ever Cabezas", "CA30001", "Ingeniería", new double[]{7.5, 8.0, 6.5}));
        estudiantes.add(new Estudiante("Susana Portillo", "PT264891", "Artes", new double[]{5.0, 6.0, 5.5}));
        estudiantes.add(new Estudiante("Beatriz Marroquín", "MG251360", "Ingenieria", new double[]{8.5, 9.0, 8.0}));

        // Mostrar información
        StringBuilder resultado = new StringBuilder("LISTA DE ESTUDIANTES :D\n\n");
        for (Estudiante e : estudiantes) {
            resultado.append(e.toString()).append("\n");
        }

        JOptionPane.showMessageDialog(null, resultado.toString());
    }

    private static void ejercicio2() {
        // Crear un rectángulo y un cuadrado
        Rectangulo rectangulo = new Rectangulo(5.0, 3.0);
        Rectangulo cuadrado = new Rectangulo(4.0);

        // Mostrar resultados
        StringBuilder resultado = new StringBuilder("FIGURAS GEOMÉTRICAS\n\n");
        resultado.append(rectangulo.toString()).append("\n");
        resultado.append(cuadrado.toString());

        JOptionPane.showMessageDialog(null, resultado.toString());
    }

    private static void ejercicio3() {
        int opcion;
        do {
            String menu = "GESTIÓN DE EMPLEADOS DE COMERCIAL BEA \n" +
                    "1. Agregar empleaditos\n" +
                    "2. Listar empleados\n" +
                    "3. Buscar empleado por ID\n" +
                    "4. Eliminar empleado\n" +
                    "0. Volver al menú principal\n" +
                    "Seleccione una opción:";

            opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));

            switch (opcion) {
                case 1:
                    agregarEmpleado();
                    break;
                case 2:
                    listarEmpleados();
                    break;
                case 3:
                    buscarEmpleado();
                    break;
                case 4:
                    eliminarEmpleado();
                    break;
            }
        } while (opcion != 0);
    }

    private static void agregarEmpleado() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Porfis ingrese el ID:"));

        // Validar que no exista el ID
        for (Empleado e : empleados) {
            if (e.getId() == id) {
                JOptionPane.showMessageDialog(null, "Error: Ya existe un empleado con este ID");
                return;
            }
        }

        String nombre = JOptionPane.showInputDialog("Ingrese nombre:");
        String puesto = JOptionPane.showInputDialog("Ingrese puesto:");
        double salario = Double.parseDouble(JOptionPane.showInputDialog("Ingrese salario:"));

        empleados.add(new Empleado(id, nombre, puesto, salario));
        JOptionPane.showMessageDialog(null, "Empleado agregado correctamente");
    }

    private static void listarEmpleados() {
        if (empleados.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay empleados registrados");
            return;
        }

        StringBuilder lista = new StringBuilder("LISTA DE EMPLEADOS\n\n");
        for (Empleado e : empleados) {
            lista.append(e.toString()).append("\n");
        }

        JOptionPane.showMessageDialog(null, lista.toString());
    }

    private static void buscarEmpleado() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese ID a buscar:"));

        for (Empleado e : empleados) {
            if (e.getId() == id) {
                JOptionPane.showMessageDialog(null, "EMPLEADO ENCONTRADO\n\n" + e.toString());
                return;
            }
        }

        JOptionPane.showMessageDialog(null, "No se encontró ningún empleado con ID: " + id);
    }

    private static void eliminarEmpleado() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese ID a eliminar:"));

        for (int i = 0; i < empleados.size(); i++) {
            if (empleados.get(i).getId() == id) {
                empleados.remove(i);
                JOptionPane.showMessageDialog(null, "Empleado eliminado correctamente");
                return;
            }
        }

        JOptionPane.showMessageDialog(null, "No se encontró ningún empleado con ID: " + id);
    }

    private static void ejercicio4() {
        // Crear vehículos
        ArrayList<Vehiculo> vehiculos = new ArrayList<>();
        vehiculos.add(new Auto("Toyota", "Corolla", 2022, 4));
        vehiculos.add(new Auto("Honda", "Civic", 2021, 2));
        vehiculos.add(new Moto("Yamaha", "MT-07", 2023, 689));
        vehiculos.add(new Moto("Kawasaki", "Ninja 400", 2022, 399));

        // Mostrar información
        StringBuilder resultado = new StringBuilder("LISTA DE VEHÍCULOS\n\n");
        for (Vehiculo v : vehiculos) {
            resultado.append(v.toString()).append("\n");
        }

        JOptionPane.showMessageDialog(null, resultado.toString());
    }

    private static void ejercicio5() {
        // Inicializar con algunos datos de ejemplo
        if (peliculas.isEmpty()) {
            peliculas.add(new Peliculaaa("P001", "Avengers: Endgame", "Acción", 181));
            peliculas.add(new Peliculaaa("P002", "BTS: the wings", "Documental", 100));
        }

        if (salas.isEmpty()) {
            salas.add(new Salaa(1, 50));
            salas.add(new Salaa(2, 30));
        }

        int opcion;
        do {
            String menu = "SISTEMA DE RESERVAS DE CINE \n" +
                    "1. Agregue su película\n" +
                    "2. Agregar sala\n" +
                    "3. Realizar reserva\n" +
                    "4. Cancelar reserva\n" +
                    "5. Mostrar reservas\n" +
                    "0. Volver al menú principal\n" +
                    "Seleccione una opción:";

            opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));

            switch (opcion) {
                case 1:
                    agregarPelicula();
                    break;
                case 2:
                    agregarSala();
                    break;
                case 3:
                    realizarReserva();
                    break;
                case 4:
                    cancelarReserva();
                    break;
                case 5:
                    mostrarReservas();
                    break;
            }
        } while (opcion != 0);
    }

    private static void agregarPelicula() {
        String codigo = JOptionPane.showInputDialog("Porfia ingrese el código de la película:");
        String titulo = JOptionPane.showInputDialog("Ingrese título:");
        String genero = JOptionPane.showInputDialog("Ingrese género:");
        int duracion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese duración (minutos):"));

        peliculas.add(new Peliculaaa(codigo, titulo, genero, duracion));
        JOptionPane.showMessageDialog(null, "Película agregada correctamente :D");
    }

    private static void agregarSala() {
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Ingrese número de sala:"));
        int capacidad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese capacidad:"));

        salas.add(new Salaa(numero, capacidad));
        JOptionPane.showMessageDialog(null, "Sala agregada correctamente");
    }

    private static void realizarReserva() {
        if (peliculas.isEmpty() || salas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Primero debe agregar películas y salas");
            return;
        }

        // Listar películas
        StringBuilder listaPeliculas = new StringBuilder("SELECCIONE UNA PELÍCULA\n\n");
        for (int i = 0; i < peliculas.size(); i++) {
            listaPeliculas.append(i + 1).append(". ").append(peliculas.get(i).getTitulo()).append("\n");
        }

        int indicePelicula = Integer.parseInt(JOptionPane.showInputDialog(listaPeliculas.toString())) - 1;

        if (indicePelicula < 0 || indicePelicula >= peliculas.size()) {
            JOptionPane.showMessageDialog(null, "Selección inválida");
            return;
        }

        // Listar salas
        StringBuilder listaSalas = new StringBuilder("SELECCIONE UNA SALA\n\n");
        for (int i = 0; i < salas.size(); i++) {
            listaSalas.append(i + 1).append(". Sala ").append(salas.get(i).getNumeroSala())
                    .append(" (Disponible: ").append(salas.get(i).getCapacidadDisponible()).append(")\n");
        }

        int indiceSala = Integer.parseInt(JOptionPane.showInputDialog(listaSalas.toString())) - 1;

        if (indiceSala < 0 || indiceSala >= salas.size()) {
            JOptionPane.showMessageDialog(null, "Selección inválida");
            return;
        }

        String nombreCliente = JOptionPane.showInputDialog("Ingrese su nombre:");
        int asientos = Integer.parseInt(JOptionPane.showInputDialog("Ingrese número de asientos:"));

        // Validar disponibilidad
        Salaa salaSeleccionada = salas.get(indiceSala);
        if (salaSeleccionada.reservarAsientos(asientos)) {
            Reservaa reserva = new Reservaa(nombreCliente, peliculas.get(indicePelicula), asientos);
            reservas.add(reserva);
            JOptionPane.showMessageDialog(null, "Reserva realizada con éxito");
        } else {
            JOptionPane.showMessageDialog(null, "No hay suficientes asientos disponibles");
        }
    }

    private static void cancelarReserva() {
        if (reservas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay reservas para cancelar");
            return;
        }

        StringBuilder listaReservas = new StringBuilder("SELECCIONE UNA RESERVA PARA CANCELAR\n\n");
        for (int i = 0; i < reservas.size(); i++) {
            Reservaa r = reservas.get(i);
            listaReservas.append(i + 1).append(". ").append(r.getNombreCliente())
                    .append(" - ").append(r.getPeliculaaa().getTitulo())
                    .append(" (").append(r.getNumeroAsientos()).append(" asientos)\n");
        }

        int indiceReserva = Integer.parseInt(JOptionPane.showInputDialog(listaReservas.toString())) - 1;

        if (indiceReserva < 0 || indiceReserva >= reservas.size()) {
            JOptionPane.showMessageDialog(null, "Selección inválida");
            return;
        }

        Reservaa reservaCancelada = reservas.remove(indiceReserva);

        // Buscar la sala correspondiente y liberar los asientos
        for (Salaa sala : salas) {
            // Asumimos que todas las salas tienen la misma capacidad inicial
            sala.cancelarReserva(reservaCancelada.getNumeroAsientos());
        }

        JOptionPane.showMessageDialog(null, "Reserva cancelada correctamente");
    }

    private static void mostrarReservas() {
        if (reservas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay reservas realizadas :D");
            return;
        }

        StringBuilder lista = new StringBuilder("RESERVAS REALIZADAS\n\n");
        for (Reservaa r : reservas) {
            lista.append(r.toString()).append("\n");
        }

        JOptionPane.showMessageDialog(null, lista.toString());
    }

}
