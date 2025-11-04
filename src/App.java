import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayQueue<Job> cola = new ArrayQueue<>(100);
        ArrayStack<Job> pila = new ArrayStack<>(100);
        SinglyLinkedList<Job> bitacora = new SinglyLinkedList<>();

        while (true) {
            String linea = sc.nextLine().trim();
            if (linea.equals("")) continue;

            String[] partes = linea.split(" ");
            String comando = partes[0].toUpperCase();

            switch (comando) {
                case "ADD":
                    if (partes.length < 2) {
                        System.out.println("Falta ID de trabajo");
                    } else {
                        Job nuevo = new Job(partes[1]);
                        cola.enqueue(nuevo);
                    }
                    break;

                case "PROCESS":
                    if (partes.length < 2) {
                        System.out.println("Falta numero de trabajos");
                        break;
                    }
                    int n = Integer.parseInt(partes[1]);
                    for (int i = 0; i < n && !cola.estaVacia(); i++) {
                        pila.push(cola.dequeue());
                    }
                    break;

                case "COMMIT":
                    while (!pila.estaVacia()) {
                        bitacora.agregarAlFinal(pila.pop());
                    }
                    break;

                case "ROLLBACK":
                    if (partes.length < 2) {
                        System.out.println("Falta numero de trabajos");
                        break;
                    }
                    int m = Integer.parseInt(partes[1]);
                    int disponibles = bitacora.tamano();
                    int aRevertir = Math.min(m, disponibles);
                    for (int i = 0; i < aRevertir; i++) {
                        Job trabajo = bitacora.eliminarUltimo();
                        cola.agregarAlFrente(trabajo);
                    }
                    break;

                case "PRINT":
                    System.out.println("QUEUE (pendientes): " + cola);
                    System.out.println("STACK (procesando): " + pila);
                    System.out.println("BITACORA (confirmados): " + bitacora);
                    break;

                case "END":
                    System.out.println("=== ESTADO FINAL ===");
                    System.out.println("QUEUE (pendientes): " + cola);
                    System.out.println("STACK (procesando): " + pila);
                    System.out.println("BITACORA (confirmados): " + bitacora);
                    sc.close();
                    return;

                default:
                    System.out.println("Comando no valido");
            }
        }
    }
}
