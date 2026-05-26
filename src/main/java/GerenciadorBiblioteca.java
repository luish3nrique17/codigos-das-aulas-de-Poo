// GerenciadorBiblioteca.java
import java.util.ArrayList;
import java.util.List;

public class GerenciadorBiblioteca {
    private List<Livro> acervo;

    public GerenciadorBiblioteca() {
        this.acervo = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) {
        if (!acervo.contains(livro)) {
            acervo.add(livro);
            System.out.println("Livro adicionado com sucesso: " + livro.getTitulo());
        } else {
            System.out.println("Aviso: Livro com este ISBN já existe no acervo.");
        }
    }

    // Mét0do que lança a Exceção do Passo 1
    public Livro buscarPorIsbn(String isbn) throws LivroNaoEncontradoException, Throwable {
        for (Livro livro : acervo) {
            if (livro.getIsbn().equalsIgnoreCase(isbn)) {
                return livro;
            }
        }
        throw new Throwable("Livro com o ISBN '" + isbn + "' não foi encontrado no acervo.");
    }

    public List<Livro> getAcervo() {
        return new ArrayList<>(acervo); // Retorna uma cópia para proteger o encapsulamento
    }
}