public class Livro {
    private final String isbn;
    private final String titulo;
    private double preco;

    public Livro(String isbn, String titulo, double preco) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.preco = preco;
    }

    public String getIsbn() { return isbn; }
    public double getPreco() { return preco; }
    // Getters e outros métodos de dado...
}