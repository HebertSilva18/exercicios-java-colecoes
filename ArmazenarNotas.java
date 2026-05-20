import java.util.ArrayList;

public class ArmazenarNotas {
    public static void main(String[] args) {
        ArrayList<Double> notas = new ArrayList<>();

        notas.add(8.5);
        notas.add(7.0);
        notas.add(9.0);
        notas.add(6.5);

        double soma = 0;

        for (int i = 0; i < notas.size(); i++) {
            soma += notas.get(i);
        }

        double media = soma / notas.size();

        System.out.println("Notas armazenadas: " + notas);
        System.out.println("Media: " + media);

        if (media >= 7) {
            System.out.println("A turma ficou com media maior ou igual a 7");
        } else {
            System.out.println("A turma ficou com media menor que 7");
        }
    }
}
