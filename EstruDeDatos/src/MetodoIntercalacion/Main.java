package MetodoIntercalacion;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        try {
            // Ruta del archivo CSV
            String archivo = "clientes.csv"; // Cambia si está en otra carpeta

            // Leer clientes del CSV
            List<Cliente> clientes = LectorCSV.leerClientes(archivo);

            System.out.println("=== LISTA ORIGINAL ===");
            clientes.forEach(System.out::println);

            // Ordenar usando MergeSort
            MergeSort<Cliente> ms = new MergeSort<>();
            ms.sort(clientes);

            System.out.println("\n=== LISTA ORDENADA POR CLAVE ===");
            clientes.forEach(System.out::println);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

