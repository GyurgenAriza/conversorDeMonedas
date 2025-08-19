package conversorMonedas;

import java.util.Map;
import java.util.Scanner;

public class Conversor {

    public static void mostrarMenu() {
        System.out.println("**************************************************");
        System.out.println(" Sea bienvenido/a al Conversor de Moneda =]");
        System.out.println("**************************************************");
        System.out.println("1) Dólar (USD) => Peso argentino (ARS)");
        System.out.println("2) Peso argentino (ARS) => Dólar (USD)");
        System.out.println("3) Dólar (USD) => Real brasileño (BRL)");
        System.out.println("4) Real brasileño (BRL) => Dólar (USD)");
        System.out.println("5) Dólar (USD) => Peso colombiano (COP)");
        System.out.println("6) Peso colombiano (COP) => Dólar (USD)");
        System.out.println("7) Dólar (USD) => Peso chileno (CLP)");
        System.out.println("8) Peso chileno (CLP) => Dólar (USD)");
        System.out.println("9) Dólar (USD) => Boliviano boliviano (BOB)");
        System.out.println("10) Boliviano boliviano (BOB) => Dólar (USD)");
        System.out.println("11) Salir");
        System.out.println("**************************************************");
        System.out.print("Elija una opción válida: ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;


        ApiCliente apiCliente = new ApiCliente();
        AnalizadorJson analizador = new AnalizadorJson();
        String json = apiCliente.obtenerDatos();
        Map<String, Double> tasas = analizador.obtenerTasas(json);

        do {
            mostrarMenu();
            opcion = scanner.nextInt();

            if (opcion >= 1 && opcion <= 10) {
                System.out.print("Ingrese el monto a convertir: ");
                double monto = scanner.nextDouble();
                double resultado = 0;

                switch (opcion) {
                    case 1: // USD -> ARS
                        resultado = monto * tasas.get("ARS");
                        System.out.println(monto + " USD = " + resultado + " ARS");
                        break;
                    case 2: // ARS -> USD
                        resultado = monto / tasas.get("ARS");
                        System.out.println(monto + " ARS = " + resultado + " USD");
                        break;
                    case 3: // USD -> BRL
                        resultado = monto * tasas.get("BRL");
                        System.out.println(monto + " USD = " + resultado + " BRL");
                        break;
                    case 4: // BRL -> USD
                        resultado = monto / tasas.get("BRL");
                        System.out.println(monto + " BRL = " + resultado + " USD");
                        break;
                    case 5: // USD -> COP
                        resultado = monto * tasas.get("COP");
                        System.out.println(monto + " USD = " + resultado + " COP");
                        break;
                    case 6: // COP -> USD
                        resultado = monto / tasas.get("COP");
                        System.out.println(monto + " COP = " + resultado + " USD");
                        break;
                    case 7: // USD -> CLP
                        resultado = monto * tasas.get("CLP");
                        System.out.println(monto + " USD = " + resultado + " CLP");
                        break;
                    case 8: // CLP -> USD
                        resultado = monto / tasas.get("CLP");
                        System.out.println(monto + " CLP = " + resultado + " USD");
                        break;
                    case 9: // USD -> BOB
                        resultado = monto * tasas.get("BOB");
                        System.out.println(monto + " USD = " + resultado + " BOB");
                        break;
                    case 10: // BOB -> USD
                        resultado = monto / tasas.get("BOB");
                        System.out.println(monto + " BOB = " + resultado + " USD");
                        break;
                }
            } else if (opcion == 11) {
                System.out.println("Gracias por usar el conversor. ¡Hasta luego!");
            } else {
                System.out.println("Opción no válida, intente nuevamente.");
            }

            System.out.println();

        } while (opcion != 11);

        scanner.close();
    }
}
