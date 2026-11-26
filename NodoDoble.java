package ListasDobles;

public class NodoDoble {
    private int dato;
    private NodoDoble siguiente;
    private NodoDoble anterior;

    public NodoDoble(int x) {
        dato = x;
        siguiente = null;
        anterior = null;
    }

    public int getDato() {
        return dato;
    }

    public void setDato(int x) {
        dato = x;
    }

    public NodoDoble getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoDoble sig) {
        siguiente = sig;
    }

    public NodoDoble getAnterior() {
        return anterior;
    }

    public void setAnterior(NodoDoble ant) {
        anterior = ant;
    }
}
