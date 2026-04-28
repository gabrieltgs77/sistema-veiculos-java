import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<Veiculo> lista = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n===== SISTEMA DE ESTOQUE DE VEÍCULOS =====");
            System.out.println("1 - Cadastrar veículo");
            System.out.println("2 - Listar veículos");
            System.out.println("3 - Buscar veículo por modelo");
            System.out.println("4 - Atualizar veículo");
            System.out.println("5 - Remover veículo");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = teclado.nextInt();
            teclado.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("\n=== Cadastro de Veículo ===");

                    System.out.print("Modelo: ");
                    String modelo = teclado.nextLine();

                    System.out.print("Marca: ");
                    String marca = teclado.nextLine();

                    System.out.print("Ano: ");
                    int ano = teclado.nextInt();
                    teclado.nextLine();

                    System.out.print("Cor: ");
                    String cor = teclado.nextLine();

                    System.out.print("Preço: ");
                    double preco = teclado.nextDouble();

                    System.out.print("Quilometragem: ");
                    double km = teclado.nextDouble();
                    teclado.nextLine();

                    System.out.print("Status (Disponível/Vendido): ");
                    String status = teclado.nextLine();

                    Veiculo novo = new Veiculo(modelo, marca, ano, cor, preco, km, status);
                    lista.add(novo);

                    System.out.println("Veículo cadastrado com sucesso!");
                    break;

                case 2:
    System.out.println("\n=== Lista de Veículos ===");

    if (lista.isEmpty()) {
        System.out.println("Nenhum veículo cadastrado.");
    } else {
        for (Veiculo v : lista) {
            v.exibirDados();
        }
    }
    break;

                case 3:
    System.out.println("\n=== Buscar Veículo por Modelo ===");
    System.out.print("Digite o modelo: ");
    String buscaModelo = teclado.nextLine();

    boolean encontrado = false;

    for (Veiculo v : lista) {
        if (v.modelo.equalsIgnoreCase(buscaModelo)) {
            v.exibirDados();
            encontrado = true;
        }
    }

    if (!encontrado) {
        System.out.println("Veículo não encontrado.");
    }
    break;

                case 4:
    System.out.println("\n=== Atualizar Veículo ===");
    System.out.print("Digite o modelo do veículo: ");
    String modeloAtualizar = teclado.nextLine().trim();

    boolean atualizado = false;

    for (Veiculo v : lista) {
        if (v.modelo.trim().equalsIgnoreCase(modeloAtualizar)) {

            System.out.print("Novo preço: ");
            v.preco = teclado.nextDouble();

            System.out.print("Nova quilometragem: ");
            v.quilometragem = teclado.nextDouble();
            teclado.nextLine();

            System.out.print("Novo status: ");
            v.status = teclado.nextLine();

            System.out.println("Veículo atualizado com sucesso!");
            atualizado = true;
        }
    }

    if (!atualizado) {
        System.out.println("Veículo não encontrado.");
    }
    break;

                case 5:
    System.out.println("\n=== Remover Veículo ===");
    System.out.print("Digite o modelo do veículo: ");
    String modeloRemover = teclado.nextLine().trim();

    boolean removido = false;

    for (int i = 0; i < lista.size(); i++) {
        if (lista.get(i).modelo.trim().equalsIgnoreCase(modeloRemover)) {
            lista.remove(i);
            System.out.println("Veículo removido com sucesso!");
            removido = true;
            break;
        }
    }

    if (!removido) {
        System.out.println("Veículo não encontrado.");
    }
    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        teclado.close();
    }
}