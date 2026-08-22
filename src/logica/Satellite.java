package logica;

import modelo.Bag;
import modelo.Parcela;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class Satellite {

    private Queue<Parcela> filaParcelas;
    private Bag<Character> inventarioVitaminas;

    private int totalNutridas;
    private int totalMuertasToxicidad;
    private int totalMuertasEscasez;
    private int totalDescartadas;

    public Satellite() {
        this.filaParcelas = new LinkedList<>();
        this.inventarioVitaminas = new Bag<>();
        this.totalNutridas = 0;
        this.totalMuertasToxicidad = 0;
        this.totalMuertasEscasez = 0;
        this.totalDescartadas = 0;
    }

    public void abastecerInventario(int cantidad) {
        Random random = new Random();
        for (int i = 0; i < cantidad; i++) {
            if (random.nextBoolean()) {
                inventarioVitaminas.agregar('P');
            } else {
                inventarioVitaminas.agregar('I');
            }
        }
    }

    public void agregarParcela(Parcela parcela) {
        filaParcelas.offer(parcela);
    }

    public void mostrarInventario(String titulo) {
        int p = inventarioVitaminas.contar('P');
        int i = inventarioVitaminas.contar('I');
        System.out.println(titulo + " : Vitamina P: " + p + " | Vitamina I: " + i + " | Total: " + inventarioVitaminas.size());
    }

    public void iniciarSimulacion() {

        int numeroParcela = 1;

        while (!filaParcelas.isEmpty()) {

            Parcela parcela = filaParcelas.poll();

            System.out.println("\n Procesando Parcela "+ numeroParcela +"\n (lat: "+parcela.getLatitud() +", lon: " + parcela.getLongitud() + ")");
            numeroParcela++;

            DecodificadorTele.procesar(parcela);

            int nt = parcela.getNivelToxicidad();
            int reqP = parcela.getVitaminaPRequerida();
            int reqI = parcela.getVitaminaIRequerida();

            System.out.println("Nivel de Toxicidad (NT): "+ nt);
            System.out.println("Vitamina P: "+ reqP +" | Vitamina I: "+ reqI);

            if (nt == -999) {
                parcela.setEstadoFinal("DESCARTADA POR ERROR DE HARDWARE");
                totalDescartadas++;
                System.out.println("Resultado: DESCARTADA POR ERROR DE HARDWARE");

            } else if (nt <= 0) {
                parcela.setEstadoFinal("MUERTA POR TOXICIDAD");
                totalMuertasToxicidad++;
                System.out.println("Resultado: MUERTA POR TOXICIDAD  ");

            } else {
                int disponibleP = inventarioVitaminas.contar('P');
                int disponibleI = inventarioVitaminas.contar('I');

                if (disponibleP >= reqP && disponibleI >= reqI) {

                    for (int i = 0; i < reqP; i++) {
                        inventarioVitaminas.sacar('P');
                    }
                    for (int i = 0; i < reqI; i++) {
                        inventarioVitaminas.sacar('I');
                    }

                    parcela.setEstadoFinal("NUTRIDA");
                    totalNutridas++;
                    System.out.println("Resultado: NUTRIDA (se extrajeron "+reqP +" P y "+ reqI +" I)");
                } else {
                    parcela.setEstadoFinal("MUERTA POR ESCASEZ");
                    totalMuertasEscasez++;
                    System.out.println("Resultado: MUERTA POR ESCASEZ (inventario insuficiente, disponible P: " + disponibleP + " I: " + disponibleI + ")");
                }
            }

            System.out.println("\nEstado guardado en la parcela: "+ parcela+"\n");
        }
    }

    public int getTotalNutridas() { return totalNutridas; }
    public int getTotalMuertasToxicidad() { return totalMuertasToxicidad; }
    public int getTotalMuertasEscasez() { return totalMuertasEscasez; }
    public int getTotalDescartadas() { return totalDescartadas; }

    public int contarVitaminaDisponible(char tipo) {
        return inventarioVitaminas.contar(tipo);
    }

    public void agregarVitaminaManual(char tipo) {
        inventarioVitaminas.agregar(tipo);
    }

    public void mostrarConsolidado() {
        int totalProcesadas = totalNutridas + totalMuertasToxicidad + totalMuertasEscasez + totalDescartadas;

        System.out.println("\n   CONSOLIDADO FINAL                   ");
        System.out.println("Parcelas NUTRIDAS (Salvadas): " + totalNutridas);
        System.out.println("Parcelas MUERTAS POR TOXICIDAD: " + totalMuertasToxicidad);
        System.out.println("Parcelas MUERTAS POR ESCASEZ: " + totalMuertasEscasez);
        System.out.println("Parcelas DESCARTADAS (Hardware): " + totalDescartadas);
        System.out.println("Total: " + totalProcesadas);

    }
}