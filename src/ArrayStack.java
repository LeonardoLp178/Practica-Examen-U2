public class ArrayStack<T> {
    private Object[] datos;
    private int tope;
    private int capacidad;

    public ArrayStack(int capacidad) {
        this.capacidad = capacidad;
        datos = new Object[capacidad];
        tope = -1;
    }
    public boolean estaVacia() {
        return tope == -1;
    }
    public void push(T item) {
        if (tope == capacidad - 1) {
            System.out.println("La pila esta llena");
            return;
        }
        datos[++tope] = item;
    }
    @SuppressWarnings("unchecked")
    public T pop() {
        if (estaVacia()) {
            System.out.println("La pila esta vacia");
            return null;
        }
        return (T) datos[tope--];
    }
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i <= tope; i++) {
            sb.append(datos[i]);
            if (i < tope) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
