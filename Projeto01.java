import java.util.ArrayList;
import java.util.Scanner;

public class Projeto01 {

    public static void main(String[] args) {

        Scanner sistema = new Scanner(System.in);
        ArrayList<Chamado> chamados = new ArrayList<>();

        int opcao = 0;

        while (opcao != 3) {

            System.out.println("=== Sistema de Chamados ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Sair");

            opcao = sistema.nextInt();

            switch (opcao) {

                case 1:
                    System.out.println("Digite o título do chamado:");
                    String titulo = sistema.next();

                    Chamado novo = new Chamado();
                    novo.chamado = titulo;

                    chamados.add(novo);

                    System.out.println("Chamado cadastrado!");
                    break;

                case 2:
                    System.out.println("=== Lista de Chamados ===");

                    for (Chamado c : chamados) {
                        System.out.println("Chamado: " + c.chamado);
                        System.out.println("--------------------");
                    }
                    break;

                case 3:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}