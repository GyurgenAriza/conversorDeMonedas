package conversorMonedas;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiCliente {
    private static final String API_URL = "https://v6.exchangerate-api.com/v6/c8a9e37b6673b6fdfbc0eb2b/latest/USD";

    public String obtenerDatos() {
        StringBuilder resultado = new StringBuilder();
        try {
            URL url = new URL(API_URL);
            HttpURLConnection conexion = (HttpURLConnection) url.openConnection();
            conexion.setRequestMethod("GET");

            BufferedReader lector = new BufferedReader(new InputStreamReader(conexion.getInputStream()));
            String linea;
            while ((linea = lector.readLine()) != null) {
                resultado.append(linea);
            }
            lector.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return resultado.toString();
    }
}
