import logica.DecodificadorTele;
import logica.Satellite;
import modelo.Parcela;
import java.util.ArrayList;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        String[][] casos = {
                {"5", "3", "+", "2", "*", "4", "+"},
                {"-5", "DUP", "ABS", "+"},
                {"10", "2", "SWAP", "-", "4", "*"},
                {"15", "100", "POP", "5", "/"},
                {"8", "POP", "POP", "5", "+"}
        };

        System.out.println("Pruebas fase 1");

        for (int i = 0; i < casos.length; i++) {
            Parcela parcelaPrueba = new Parcela(0, 0, casos[i]);

            DecodificadorTele.procesar(parcelaPrueba);

            int resultado = parcelaPrueba.getNivelToxicidad();

            System.out.println("caso" + i + "=" + resultado);
        }

        System.out.println("\nSimulacion Fase 2");

        Random random = new Random();

        Satellite satelite = new Satellite();

        satelite.abastecerInventario(100);
        satelite.mostrarInventario("Inventario Inicial");

        int cantidadParcelas = 30;
        for (int i = 0; i < cantidadParcelas; i++) {

            double lat = -90 + (180 * random.nextDouble());
            double lon = -180 + (360 * random.nextDouble());

            String[] telemetria = generarTelemetria(random);

            Parcela parcela = new Parcela(lat, lon, telemetria);
            satelite.agregarParcela(parcela);
        }

        satelite.iniciarSimulacion();

        System.out.println();
        satelite.mostrarInventario("Inventario Final");

        satelite.mostrarConsolidado();
    }

    private static String[] generarTelemetria(Random random) {

        ArrayList<String> tokens = new ArrayList<>();
        int tamanoPila = 0;

        int longitud = 5 + random.nextInt(6);

        for (int i = 0; i < longitud; i++) {

            int opcion = random.nextInt(10);

            if (tamanoPila == 0 || opcion < 4) {
                int numero = random.nextInt(41) - 20;
                tokens.add(String.valueOf(numero));
                tamanoPila++;

            } else if (opcion < 6 && tamanoPila >= 2) {
                String[] operadores = {"+", "-", "*", "/"};
                tokens.add(operadores[random.nextInt(4)]);
                tamanoPila--;

            } else if (opcion == 6 && tamanoPila >= 1) {
                tokens.add("ABS");

            } else if (opcion == 7 && tamanoPila >= 1) {
                tokens.add("DUP");
                tamanoPila++;

            } else if (opcion == 8 && tamanoPila >= 1) {
                tokens.add("POP");
                tamanoPila--;

            } else if (opcion == 9 && tamanoPila >= 2) {
                tokens.add("SWAP");

            } else {
                int numero = random.nextInt(41) - 20;
                tokens.add(String.valueOf(numero));
                tamanoPila++;
            }
        }

        if (random.nextInt(100) < 15) {
            tokens.add("POP");
            tokens.add("POP");
            tokens.add("POP");
        }

        return tokens.toArray(new String[0]);
    }
}