package modelo;

import java.util.ArrayList;

// inventario de vitaminas
public class Bag<T> {

    private ArrayList<T> elementos;

    public Bag() {
        elementos = new ArrayList<>();
    }

    public void agregar(T elemento) {
        elementos.add(elemento);
    }

    public boolean sacar(T elemento) {
        return elementos.remove(elemento);
    }

    public int contar(T elemento) {
        int contador = 0;
        for (T e : elementos) {
            if (e.equals(elemento)) {
                contador++;
            }
        }
        return contador;
    }

    public int size() {
        return elementos.size();
    }

    public boolean estaVacia() {
        return elementos.isEmpty();
    }
}
