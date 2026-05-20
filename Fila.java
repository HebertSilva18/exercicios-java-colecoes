import java.util.Queue;
import java.util.LinkedList;

public class Fila {
    public static void main(String[] args) {
        Queue<String> fila = new LinkedList<>();

        fila.add("Joao");
        fila.add("Maria");
        fila.add("Pedro");
        fila.add("Ana");
        fila.add("Carlos");

        System.out.println("Proximo a ser atendido: " + fila.peek());

        System.out.println("Cliente atendido: " + fila.poll());
        System.out.println("Cliente atendido: " + fila.poll());

        System.out.println("Fila atualizada: " + fila);
    }
}
