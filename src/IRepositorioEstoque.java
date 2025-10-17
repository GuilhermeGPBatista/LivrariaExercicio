public interface IRepositorioEstoque {
    Estoque buscarEstoque(String isbn);
    void salvarEstoque(Estoque estoque);
}