import java.util.ArrayList;
import java.util.Scanner;

public class SistemaBiblioteca {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Livro> livros = new ArrayList<>();
        int opcao;

        do {
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Emprestar livro");
            System.out.println("4 - Devolver livro");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.print("Codigo: ");
                int codigo = sc.nextInt();
                sc.nextLine();

                System.out.print("Titulo: ");
                String titulo = sc.nextLine();

                System.out.print("Autor: ");
                String autor = sc.nextLine();

                Livro livro = new Livro(codigo, titulo, autor);
                livros.add(livro);

                System.out.println("Livro cadastrado");
            } else if (opcao == 2) {
                for (int i = 0; i < livros.size(); i++) {
                    Livro livro = livros.get(i);
                    System.out.println(livro.codigo + " - " + livro.titulo + " - " + livro.autor + " - Disponivel: " + livro.disponivel);
                }
            } else if (opcao == 3) {
                System.out.print("Codigo do livro: ");
                int codigo = sc.nextInt();
                boolean encontrado = false;

                for (int i = 0; i < livros.size(); i++) {
                    Livro livro = livros.get(i);

                    if (livro.codigo == codigo) {
                        encontrado = true;

                        if (livro.disponivel) {
                            livro.disponivel = false;
                            System.out.println("Livro emprestado");
                        } else {
                            System.out.println("Livro indisponivel");
                        }
                    }
                }

                if (!encontrado) {
                    System.out.println("Livro nao encontrado");
                }
            } else if (opcao == 4) {
                System.out.print("Codigo do livro: ");
                int codigo = sc.nextInt();
                boolean encontrado = false;

                for (int i = 0; i < livros.size(); i++) {
                    Livro livro = livros.get(i);

                    if (livro.codigo == codigo) {
                        encontrado = true;
                        livro.disponivel = true;
                        System.out.println("Livro devolvido");
                    }
                }

                if (!encontrado) {
                    System.out.println("Livro nao encontrado");
                }
            }
        } while (opcao != 0);

        sc.close();
    }
}
