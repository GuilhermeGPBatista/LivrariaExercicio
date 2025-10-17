public class CalculadoraPreco {
    private final RepositorioEstoqueMemoria repositorioLivro;

    public CalculadoraPreco(RepositorioEstoqueMemoria repositorioLivro) {
        this.repositorioLivro = repositorioLivro;
    }

    public double calcularTotal(String isbn, int quantidade, RegraFiscal fiscal) {
        Livro livro = repositorioLivro.buscarLivro(isbn);
        if (livro == null) {
            throw new IllegalArgumentException("Livro não encontrado para cálculo.");
        }

        double subtotal = livro.getPreco() * quantidade;
        double imposto = subtotal * fiscal.getTaxaImposto();
        double total = subtotal + imposto;

        System.out.printf("[Preco] Subtotal R$%.2f, Imposto (%.0f%%) R$%.2f\n",
                subtotal, fiscal.getTaxaImposto() * 100, imposto);
        return total;
    }
}
