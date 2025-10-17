//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Livraria Compacta (SOLID) ---");

        RepositorioEstoqueMemoria repositorio = new RepositorioEstoqueMemoria();
        ServicoEstoque servicoEstoque = new ServicoEstoque(repositorio);
        CalculadoraPreco calculadoraPreco = new CalculadoraPreco(repositorio);

        String isbnTeste = "101";
        RegraFiscal brasil = new RegraFiscal("BR", 0.15); // 15% de imposto
        int qtdComprada = 3;

        System.out.println("\nEstoque Inicial Livro 101: " + servicoEstoque.verificar(isbnTeste));

        double total = calculadoraPreco.calcularTotal(isbnTeste, qtdComprada, brasil);
        System.out.printf("Preço Final para %d unidades: R$%.2f\n", qtdComprada, total);

        try {
            servicoEstoque.atualizar(isbnTeste, -qtdComprada);
        } catch (Exception e) {
            System.err.println("Erro: " + e.getMessage());
        }

        System.out.println("Estoque Final Livro 101: " + servicoEstoque.verificar(isbnTeste));
    }
}