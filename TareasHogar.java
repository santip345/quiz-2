import java.util.ArrayList;


class Tarea {
    String nombre;
    String dia;
    int minutos;
    boolean completada;
    String persona;

    Tarea(String nombre, String dia, int minutos, boolean completada, String persona) {
        this.nombre = nombre;
        this.dia = dia;
        this.minutos = minutos;
        this.completada = completada;
        this.persona = persona;
    }
    
    void mostrar() {
        String estado = completada ? "Hecha" : "Pendiente";
        System.out.println(nombre + " (" + dia + ") - " + minutos + " min - " + persona + " [" + estado + "]");
    }
    int getMinutos() {
        return minutos;
    }
}


class TareaRapida extends Tarea {
    TareaRapida(String nombre, String dia, int minutos, String persona) {
        super(nombre, dia, minutos, true, persona); 
    }

    @Override
    void mostrar() {
        System.out.println("Rápida: " + nombre + " - " + minutos + " min - " + persona);
    }
}


public class TareasHogar {
    public static void main(String[] args) {

        ArrayList<Tarea> lista = new ArrayList<>();
        lista.add(new Tarea("Lavar platos", "Lunes", 15, true, "Ana"));
        lista.add(new Tarea("Pasear al perro", "Martes", 30, false, "Luis"));
        lista.add(new TareaRapida("Sacar basura", "Miércoles", 5, "Ana"));
        lista.add(new Tarea("Cocinar cena", "Jueves", 45, false, "Luis"));

        
        System.out.println("=== TAREAS DEL HOGAR ===");
        for (Tarea t : lista) {
            t.mostrar();
        }

        int suma = 0;
        for (Tarea t : lista) {
            suma += t.getMinutos();
        }
        double promedio = suma / (double) lista.size();

        System.out.println("\nTiempo promedio por tarea: " + promedio + " minutos");
    }
}