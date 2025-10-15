package Eliminacion_de_tareas_en_una_red_de_servidores;
 // Clase que representa un servidor
class Server {
    int id; // ID del servidor
    Server next; // Siguiente servidor en la lista circular
    Server prev; // Servidor anterior en la lista circular

    public Server(int id) {
        this.id = id;
    }
}
//clase4
// Clase que maneja la lista doblemente enlazada circular de servidores
class CircularDoublyLinkedList {
    private Server head; // El primer servidor en la lista
    private int size; // Número de servidores

    // Método para inicializar la lista con M servidores
    public void generateServers(int M) {
        Server last = null;
        for (int i = 1; i <= M; i++) {
            Server newServer = new Server(i);
            if (head == null) {
                head = newServer;
                head.next = head;
                head.prev = head;
            } else {
                last.next = newServer;
                newServer.prev = last;
                newServer.next = head;
                head.prev = newServer;
            }
            last = newServer;
            size++;
        }
    }

    // Método para eliminar el servidor N-ésimo
    public void removeNthServer(int N) {
        Server current = head;
        int count = 1;

        // Mientras haya más de un servidor, se sigue eliminando
        while (size > 1) {
            // Moverse al servidor N-ésimo
            for (int i = 1; i < N; i++) {
                current = current.next;
            }

            // Imprimir el estado actual de los servidores
            printServers();

            // Eliminar el servidor N-ésimo
            current.prev.next = current.next;
            current.next.prev = current.prev;
            current = current.next; // Mover al siguiente servidor
            size--;
        }
        System.out.println("Servidor sobreviviente: " + current.id);
    }

    // Método para imprimir el estado actual de los servidores
    public void printServers() {
        Server current = head;
        System.out.print("Servidores restantes: ");
        do {
            System.out.print(current.id + " ");
            current = current.next;
        } while (current != head);
        System.out.println();
    }
}

// Clase principal para controlar el proceso de apagado de servidores
public class ServerControl {
    public static void main(String[] args) {
        CircularDoublyLinkedList serverList = new CircularDoublyLinkedList();

        // Ejemplo M = 7, N = 3
        int M = 7; // Número de servidores
        int N = 3; // Servidor N-ésimo a apagar

        serverList.generateServers(M); // Genera la red de servidores
        serverList.removeNthServer(N); // Elimina el servidor N-ésimo en cada paso
    }
}

