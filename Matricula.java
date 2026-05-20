import java.util.HashMap;

public class Matricula {
    public static void main(String[] args) {
        HashMap<Integer, String> alunos = new HashMap<>();

        alunos.put(101, "Joao");
        alunos.put(102, "Maria");
        alunos.put(103, "Pedro");
        alunos.put(104, "Ana");
        alunos.put(105, "Carlos");

        int matriculaBuscada = 103;
        int matriculaRemovida = 102;

        if (alunos.containsKey(matriculaBuscada)) {
            System.out.println("Aluno encontrado: " + alunos.get(matriculaBuscada));
        } else {
            System.out.println("Aluno nao encontrado");
        }

        if (alunos.containsKey(matriculaRemovida)) {
            alunos.remove(matriculaRemovida);
            System.out.println("Aluno removido com sucesso");
        } else {
            System.out.println("Aluno nao encontrado para remover");
        }

        System.out.println("Todos os alunos cadastrados:");

        for (Integer matricula : alunos.keySet()) {
            System.out.println(matricula + " - " + alunos.get(matricula));
        }
    }
}
