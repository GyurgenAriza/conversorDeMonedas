package conversorMonedas;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.util.HashMap;
import java.util.Map;

public class AnalizadorJson {

    public Map<String, Double> obtenerTasas(String json) {
        Map<String, Double> tasas = new HashMap<>();

        JsonObject jsonObject = JsonParser.parseString(json).getAsJsonObject();
        JsonObject conversionRates = jsonObject.getAsJsonObject("conversion_rates");


        String[] monedas = {"USD", "ARS", "BOB", "BRL", "CLP", "COP"};

        for (String moneda : monedas) {
            double valor = conversionRates.get(moneda).getAsDouble();
            tasas.put(moneda, valor);
        }

        return tasas;
    }
}
