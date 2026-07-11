package ExContaBancariaHeranca.Dominio;

public class ContaPoupanca extends ContaBancaria{
    @Override
    public void computarTaxas() {
        System.out.println("Computando rendimento da Poupança (10%)...");
        double rendimento = getSaldo() * 0.10;
        depositar(rendimento);
    }
}
