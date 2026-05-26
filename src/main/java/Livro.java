// Livro.java
import java.util.Objects;

public class Livro {
    private String isbn;
    private String titulo;
    private String autor;
    private double preco;

    // Construtor Completo
    public Livro(String isbn, String titulo, String autor, double preco) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.preco = preco;
    }

    // Construtor Alternativo (Sem preço inicial)
    public Livro(String isbn, String titulo, String autor) {
        this(isbn, titulo, autor, 0.0);
    }

    // Método de negócio adicional
    public void aplicarDesconto(double porcentagem) {
        if (porcentagem > 0 && porcentagem <= 100) {
            this.preco -= this.preco * (porcentagem / 100.0);
        }
    }

    // Getters e Setters
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    // toString
    @Override
    public String toString() {
        return String.format("Livro [ISBN: %s | Título: %s | Autor: %s | Preço: R$ %.2f]",
                isbn, titulo, autor, preco);
    }

    // equals e hashCode baseados no ISBN (identificador único do livro)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Livro livro = (Livro) o;
        return Objects.equals(isbn, livro.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
}