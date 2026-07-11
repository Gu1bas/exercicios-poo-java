package ExContaBancariaHeranca.Dominio;

public class ContaCorrente extends ContaBancaria{
    @Override
    public void computarTaxas() {
        System.out.println("Computando rendimento da Conta Corrente (5%)...");
        double rendimento = getSaldo() * 0.05;
        depositar(rendimento);
        retirar(10.0);
    }
}
