import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        ArrayList<Lote> lotes = new ArrayList<>();
        int proximoId = 1;
        int opcao;

        do {
            System.out.println();
            System.out.println("=== HiveLot ===");
            System.out.println("1 - Cadastrar lote");
            System.out.println("2 - Listar lotes");
            System.out.println("3 - Classificar estoque");
            System.out.println("4 - Remover lote");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = teclado.nextInt();

            switch (opcao) {
                case 1:
                    teclado.nextLine(); // limpa o Enter que sobrou da opção

                    String tipo;

                    do {
                        System.out.print("Tipo do lote (Mel ou Chia): ");
                        tipo = teclado.nextLine().trim();

                        if (!tipo.equalsIgnoreCase("Mel") && !tipo.equalsIgnoreCase("Chia")) {
                            System.out.println("Tipo inválido. Digite Mel ou Chia.");
                        }

                    } while (!tipo.equalsIgnoreCase("Mel") && !tipo.equalsIgnoreCase("Chia"));

                    int quantidade;

                    do {
                        System.out.print("Quantidade (em Kg): ");
                        quantidade = teclado.nextInt();

                        if (quantidade <= 0) {
                            System.out.println("Quantidade inválida. Digite um número maior que zero.");
                        }

                    } while (quantidade <= 0);

                    Lote lote = new Lote(proximoId, tipo, quantidade);
                    proximoId++;

                    lotes.add(lote);

                    System.out.println("Lote cadastrado:");
                    lote.mostrar();
                    break;

                case 2:
                    if (lotes.isEmpty()) {
                        System.out.println("Nenhum lote cadastrado ainda.");
                    } else {
                        for (Lote l : lotes) {
                            l.mostrar();
                        }
                    }
                    break;

                case 3:
                    if (lotes.isEmpty()) {
                        System.out.println("Nenhum lote cadastrado ainda.");
                    } else {
                        for (Lote l : lotes) {
                            System.out.println("Lote " + l.getId() + " (" + l.getTipo() + "): "
                                    + l.getQuantidade() + " Kg -> Estoque "
                                    + l.classificarEstoque());
                        }
                    }
                    break;

                case 4:
                    if (lotes.isEmpty()) {
                        System.out.println("Nenhum lote para remover.");
                    } else {
                        System.out.print("Digite o id do lote que deseja remover: ");
                        int idBusca = teclado.nextInt();

                        boolean encontrado = false;

                        for (int i = 0; i < lotes.size(); i++) {
                            if (lotes.get(i).getId() == idBusca) {
                                lotes.remove(i);
                                encontrado = true;
                                break;
                            }
                        }

                        if (encontrado) {
                            System.out.println("Lote " + idBusca + " removido.");
                        } else {
                            System.out.println("Não existe lote com o id " + idBusca + ".");
                        }
                    }
                    break;

                case 0:
                    System.out.println("Saindo... Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida. Tente de novo.");
            }

        } while (opcao != 0);

        teclado.close();
    }
}