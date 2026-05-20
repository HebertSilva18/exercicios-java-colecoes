import java.util.HashSet;

public class AlunosPresentes {
    public static void main(String[] args) {
        HashSet<String> alunosPresentes = new HashSet<>();

        alunosPresentes.add("Joao");
        alunosPresentes.add("Maria");
        alunosPresentes.add("Pedro");
        alunosPresentes.add("Ana");
        alunosPresentes.add("Carlos");
        alunosPresentes.add("Joao");
        alunosPresentes.add("Maria");
        alunosPresentes.add("Pedro");

        System.out.println("Lista final sem repeticoes: " + alunosPresentes);
        System.out.println("Quantidade de alunos presentes: " + alunosPresentes.size());
    }
}
