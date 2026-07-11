package SistemaDeMontagemDePC.Dominio;

public class Gabinete {
    private Componente[] componentes = new Componente[5];
    int quantidadeAtual = 0;

    public void instalarPeca(PecaHardware peca) {
        if (quantidadeAtual < componentes.length) {
            componentes[quantidadeAtual] = peca;
            System.out.println("\n" + peca.getClass().getSimpleName() + " adicionado ao gabinete.");
            quantidadeAtual++;
        }
    }

    public double calcularValorTotalPC() {
        double somaTotal = 0;
        for (Componente peca : componentes) {
            if (peca != null) {
                somaTotal += peca.calcularPrecoFinal();
            }
        }
        return somaTotal;
    }
}
