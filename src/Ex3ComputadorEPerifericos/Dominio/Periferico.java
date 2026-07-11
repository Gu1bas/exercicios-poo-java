package Ex3ComputadorEPerifericos.Dominio;

public class Periferico {
    private String nome;
    private String marca;
    private double preco;

    public Periferico(String nome, String marca, double preco) {
        this.nome = nome;
        this.marca = marca;
        this.preco = preco;
    }

    public String obterDescricao() {
        return this.nome + " | " + this.marca + " | " + this.preco;
    }
}
