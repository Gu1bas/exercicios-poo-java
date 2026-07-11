package ExSistemaBILI.Dominio;

public class GerenciadorBILI {
    private ItemAcervo[] itensAcervo = new ItemAcervo[5];
    private int quantidadeAtual = 0;

    public void adicionarItem(ItemAcervo item) {
        if (quantidadeAtual < itensAcervo.length) {
            itensAcervo[quantidadeAtual] = item;
            quantidadeAtual++;
        }
    }

    public void processarMultas(int dias) {
        for (int i = 0; i < quantidadeAtual; i++) {
            if (itensAcervo[i] != null) {
                itensAcervo[i].exibirDetalhes();
                System.out.println("Valor da multa: " + itensAcervo[i].calcularMulta(dias));
            }
        }
    }
}
