package MetodoIntercalacion;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class LectorCSV {

    public static List<Cliente> leerClientes(String archivo) throws Exception {
        List<Cliente> lista = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(archivo));

        String linea;
        while ((linea = br.readLine()) != null) {
            String[] datos = linea.split(",");

            Cliente c = new Cliente(
                Integer.parseInt(datos[0]),
                datos[1],
                Double.parseDouble(datos[2]),
                datos[3],
                datos[4]
            );

            lista.add(c);
        }

        br.close();
        return lista;
    }
}
