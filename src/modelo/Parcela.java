package modelo;

import java.util.Objects;

public class Parcela {

    private double latitud;
    private double longitud;
    private String[] telemetria;

    private int nivelToxicidad;
    private int vitaminaPRequerida;
    private int vitaminaIRequerida;

    private String estadoFinal;

    public Parcela(double latitud, double longitud, String[] telemetria) {
        this.latitud = latitud;
        this.longitud = longitud;
        this.telemetria = telemetria;
        this.estadoFinal = "No procesado";
    }

    public double getLatitud() { return latitud; }
    public double getLongitud() { return longitud; }
    public String[] getTelemetria() { return telemetria; }

    public int getNivelToxicidad() { return nivelToxicidad; }
    public void setNivelToxicidad(int nivelToxicidad) { this.nivelToxicidad = nivelToxicidad; }

    public int getVitaminaPRequerida() { return vitaminaPRequerida; }
    public void setVitaminaPRequerida(int vitaminaPRequerida) { this.vitaminaPRequerida = vitaminaPRequerida; }

    public int getVitaminaIRequerida() { return vitaminaIRequerida; }
    public void setVitaminaIRequerida(int vitaminaIRequerida) { this.vitaminaIRequerida = vitaminaIRequerida; }

    public String getEstadoFinal() { return estadoFinal; }
    public void setEstadoFinal(String estadoFinal) { this.estadoFinal = estadoFinal; }

    @Override
    public String toString() {
        return "Parcela [lat="+ latitud+", lon="+longitud+
                ", NT="+nivelToxicidad+
                ", vitaminaP="+vitaminaPRequerida+
                ", vitaminaI="+vitaminaIRequerida+
                ", estado="+estadoFinal+"]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Parcela)) {
            return false;
        }
        Parcela otra = (Parcela) obj;
        return Double.compare(latitud, otra.latitud) == 0
                && Double.compare(longitud, otra.longitud) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(latitud, longitud);
    }
}
