import java.util.HashMap;
import java.util.Map;

public class RepositorioEstoqueMemoria implements IRepositorioEstoque {
    private final Map<String, Livro> livros = new HashMap<>();
    private final Map<String, Estoque> estoqueMap = new HashMap<>();

    public RepositorioEstoqueMemoria() {
        Livro l1 = new Livro("101", "POO Avancada", 80.00);
        livros.put(l1.getIsbn(), l1);
        estoqueMap.put(l1.getIsbn(), new Estoque("101", 10));
    }

    @Override
    public Estoque buscarEstoque(String isbn) {
        return estoqueMap.get(isbn);
    }

    @Override
    public void salvarEstoque(Estoque estoque) {
        estoqueMap.put(estoque.getIsbn(), estoque);
    }

    public Livro buscarLivro(String isbn) {
        return livros.get(isbn);
    }
}
