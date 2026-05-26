public class SistemaPrincipal {
}
// SistemaPrincipal.java
import java.util.InputMismatchException;
import java.util.Scanner;

public class SistemaPrincipal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorBiblioteca biblioteca = new GerenciadorBiblioteca();

        System.out.println("=== SISTEMA DE GERENCIAMENTO DE BIBLIOTECA ===");

        // Cadastro manual de 2 livros para demonstração
        for (int i = 1; i <= 2; i++) {
            System.out.println("\nCadastro do Livro #" + i);
            System.out.print("ISBN: ");
            String isbn = scanner.nextLine();
            System.out.print("Título: ");
            String titulo = scanner.nextLine();
            System.out.print("Autor: ");
            String autor = scanner.nextLine();

            double preco = 0.0;
            boolean precoValido = false;

            // TRATAMENTO DE EXCEÇÃO: Garantir entrada numérica válida
            while (!precoValido) {
                try {
                    System.out.print("Preço: R$ ");
                    preco = scanner.nextDouble();
                    precoValido = true;
                } catch (InputMismatchException e) {
                    System.out.println("Erro: O preço deve ser um valor numérico (use vírgula/ponto dependendo do sistema).");
                } finally {
                    scanner.nextLine(); // Limpa o buffer do teclado
                }
            }

            Livro novoLivro = new Livro(isbn, titulo, autor, preco);
            biblioteca.adicionarLivro(novoLivro);
        }

        // Menu de busca para testar a exceção de negócio do Passo 1
        System.out.println("\n===ÁREA DE BUSCA DE LIVROS ===");
        System.out.print("Digite o ISBN do livro que deseja buscar: ");
        String isbnBusca = scanner.nextLine();

        // TRATAMENTO DE EXCEÇÃO: Tratando a exceção customizada lançada pelo método buscarPorIsbn
        try {
            Livro livroEncontrado = biblioteca.buscarPorIsbn(isbnBusca);
            System.out.println("\n[Sucesso] Livro Encontrado:");
            System.out.println(livroEncontrado);

            // Testando o método de desconto
            livroEncontrado.aplicarDesconto(10); // 10% de desconto
            System.out.println("Após aplicar 10% de desconto: R$ " + livroEncontrado.getPreco());

        } catch (LivroNaoEncontradoException e) {
            System.out.println("\n[ERRO DE NEGÓCIO] " + e.getMessage());
        }

        System.out.println("\n=== FIM DO PROGRAMA ===");
        scanner.close();
    }
}