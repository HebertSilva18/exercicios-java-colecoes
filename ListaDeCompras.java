import java.util.ArrayList;

public class ListaDeCompras {
    public static void main(String[] args) {
        ArrayList<String> produtos = new ArrayList<>();

        produtos.add("Arroz");
        produtos.add("Feijao");
        produtos.add("Macarrao");
        produtos.add("Carne");
        produtos.add("Sabao");

        System.out.println("Produtos cadastrados:");

        for (int i = 0; i < produtos.size(); i++) {
            System.out.println(produtos.get(i));
        }

        System.out.println("Quantidade total de produtos: " + produtos.size());
    }
}
