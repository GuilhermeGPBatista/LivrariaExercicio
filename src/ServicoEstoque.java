public class ServicoEstoque {
    private final IRepositorioEstoque repositorio;

    public ServicoEstoque(IRepositorioEstoque repositorio) {
        this.repositorio = repositorio;
    }

    public void atualizar(String isbn, int quantidadeMovimento) {
        Estoque estoque = repositorio.buscarEstoque(isbn);
        if (estoque == null) {
            throw new IllegalArgumentException("Livro não encontrado.");
        }

        int novaQuantidade = estoque.getQuantidade() + quantidadeMovimento;

        if (novaQuantidade < 0) {
            throw new IllegalStateException("Estoque insuficiente para a baixa.");
        }

        estoque.setQuantidade(novaQuantidade);
        repositorio.salvarEstoque(estoque);
        System.out.printf("[Estoque] Livro %s: Nova Quantidade %d\n", isbn, novaQuantidade);
    }

    public int verificar(String isbn) {
        Estoque estoque = repositorio.buscarEstoque(isbn);
        return estoque != null ? estoque.getQuantidade() : 0;
    }
}
