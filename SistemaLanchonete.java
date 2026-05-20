import java.util.ArrayList;
import java.util.Scanner;

public class SistemaLanchonete {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Pedido> pedidos = new ArrayList<>();
        int opcao;

        do {
            System.out.println("1 - Cadastrar pedido");
            System.out.println("2 - Listar pedidos");
            System.out.println("3 - Atualizar status de um pedido");
            System.out.println("4 - Buscar pedido pelo numero");
            System.out.println("5 - Mostrar valor total dos pedidos");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.print("Numero do pedido: ");
                int numero = sc.nextInt();
                sc.nextLine();

                System.out.print("Nome do cliente: ");
                String nomeCliente = sc.nextLine();

                System.out.print("Item pedido: ");
                String itemPedido = sc.nextLine();

                System.out.print("Valor: ");
                String valorTexto = sc.nextLine();
                double valor = Double.parseDouble(valorTexto.replace(",", "."));

                Pedido pedido = new Pedido(numero, nomeCliente, itemPedido, valor);
                pedidos.add(pedido);

                System.out.println("Pedido cadastrado");
            } else if (opcao == 2) {
                for (int i = 0; i < pedidos.size(); i++) {
                    Pedido pedido = pedidos.get(i);
                    System.out.println(pedido.numero + " - " + pedido.nomeCliente + " - " + pedido.itemPedido + " - " + pedido.valor + " - " + pedido.status);
                }
            } else if (opcao == 3) {
                System.out.print("Numero do pedido: ");
                int numero = sc.nextInt();
                sc.nextLine();
                boolean encontrado = false;

                for (int i = 0; i < pedidos.size(); i++) {
                    Pedido pedido = pedidos.get(i);

                    if (pedido.numero == numero) {
                        encontrado = true;
                        System.out.print("Novo status: ");
                        pedido.status = sc.nextLine();
                        System.out.println("Status atualizado");
                    }
                }

                if (!encontrado) {
                    System.out.println("Pedido nao encontrado");
                }
            } else if (opcao == 4) {
                System.out.print("Numero do pedido: ");
                int numero = sc.nextInt();
                boolean encontrado = false;

                for (int i = 0; i < pedidos.size(); i++) {
                    Pedido pedido = pedidos.get(i);

                    if (pedido.numero == numero) {
                        encontrado = true;
                        System.out.println(pedido.numero + " - " + pedido.nomeCliente + " - " + pedido.itemPedido + " - " + pedido.valor + " - " + pedido.status);
                    }
                }

                if (!encontrado) {
                    System.out.println("Pedido nao encontrado");
                }
            } else if (opcao == 5) {
                double total = 0;

                for (int i = 0; i < pedidos.size(); i++) {
                    total += pedidos.get(i).valor;
                }

                System.out.println("Valor total dos pedidos: " + total);
            }
        } while (opcao != 0);

        sc.close();
    }
}
