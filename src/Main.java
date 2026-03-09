import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        HttpClient client = HttpClient.newHttpClient();

        int opcao = -1;

        while (opcao != 2) {

            System.out.println("\n===== LiterAlura =====");
            System.out.println("1 - Buscar livro pelo título");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {

                System.out.print("Digite o nome do livro: ");
                String livro = scanner.nextLine();

                String endereco = "https://gutendex.com/books/?search=" + livro.replace(" ", "%20");

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(endereco))
                        .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

                System.out.println("\nResultado da busca:");
                System.out.println(response.body());

            } else if (opcao == 2) {

                System.out.println("Encerrando programa...");

            } else {

                System.out.println("Opção inválida.");

            }
        }

        scanner.close();
    }
}