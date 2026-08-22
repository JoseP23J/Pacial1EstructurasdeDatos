package logica;

import java.util.Stack;
import modelo.Parcela;

public class DecodificadorTele {

    public static void procesar(Parcela parcela) {

        String[] telemetria = parcela.getTelemetria();

        int contadorPares = 0;
        int contadorImpares = 0;

        try {

            Stack<Integer> Pila = new Stack<>();

            for (int i = 0; i < telemetria.length; i++) {

                String caracter = telemetria[i];

                if (caracter.equals("+") || caracter.equals("-") || caracter.equals("*") || caracter.equals("/")) {

                    Integer num1 = Pila.pop(); // derecho
                    Integer num2 = Pila.pop(); // izquierdo
                    Integer Operacion = null;

                    if (caracter.equals("+")) {
                        Operacion = num2 + num1;
                    } else if (caracter.equals("-")) {
                        Operacion = num2 - num1;
                    } else if (caracter.equals("*")) {
                        Operacion = num1 * num2;
                    } else {
                        Operacion = num2 / num1;
                    }

                    Pila.push(Operacion);

                    if (Operacion % 2 == 0) {
                        contadorPares++;
                    } else {
                        contadorImpares++;
                    }

                } else if (caracter.equals("ABS") || caracter.equals("POP") || caracter.equals("DUP") || caracter.equals("SWAP")) {

                    if (caracter.equals("ABS")) {

                        Integer numero = Pila.pop();
                        Integer resultado = Math.abs(numero);
                        Pila.push(resultado);

                        if (resultado % 2 == 0) {
                            contadorPares++;
                        } else {
                            contadorImpares++;
                        }

                    } else if (caracter.equals("DUP")) {
                        Integer numero = Pila.peek();
                        Pila.push(numero);

                    } else if (caracter.equals("POP")) {
                        Pila.pop();

                    } else { // SWAP
                        Integer num1 = Pila.pop();
                        Integer num2 = Pila.pop();

                        Pila.push(num1);
                        Pila.push(num2);
                    }

                } else {
                    int num = Integer.parseInt(caracter);
                    Pila.push(num);

                    if (num % 2 == 0) {
                        contadorPares++;
                    } else {
                        contadorImpares++;
                    }
                }
            }

            int resultadoFinal = Pila.pop();

            parcela.setNivelToxicidad(resultadoFinal);
            parcela.setVitaminaPRequerida(contadorPares);
            parcela.setVitaminaIRequerida(contadorImpares);

        } catch (Exception e) {
            parcela.setNivelToxicidad(-999);
            parcela.setVitaminaPRequerida(0);
            parcela.setVitaminaIRequerida(0);
        }
    }
}