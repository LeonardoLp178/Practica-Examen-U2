public class ArrayQueue<T> {
    private Object[] datos;
    private int frente;
    private int finalCola;
    private int tamano;
    private int capacidad;

    public ArrayQueue(int capacidad) {
        this.capacidad = capacidad;
        datos = new Object[capacidad];
        frente = 0;
        finalCola = -1;
        tamano = 0;
    }
    public boolean estaVacia() {
        return tamano == 0;
    }
    public void enqueue(T item) {
        if (tamano == capacidad) {
            System.out.println("La cola esta llena");
            return;
        }
        finalCola = (finalCola + 1) % capacidad;
        datos[finalCola] = item;
        tamano++;
    }
    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (estaVacia()) {
            System.out.println("La cola esta vacia");
            return null;
        }
        T item = (T) datos[frente];
        frente = (frente + 1) % capacidad;
        tamano--;
        return item;
    }
    public void agregarAlFrente(T item) {
        if (tamano == capacidad) {
            System.out.println("La cola esta llena");
            return;
        }
        frente = (frente - 1 + capacidad) % capacidad;
        datos[frente] = item;
        tamano++;
    }
    public int tamano() {
        return tamano;
    }
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < tamano; i++) {
            int index = (frente + i) % capacidad;
            sb.append(datos[index]);
            if (i < tamano - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
