public class Estoque {
    private final String isbn;
    private int quantidade;

    public Estoque(String isbn, int quantidade) {
        this.isbn = isbn;
        this.quantidade = quantidade;
    }

    public String getIsbn() { return isbn; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
}