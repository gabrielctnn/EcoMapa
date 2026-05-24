package br.unip.ecomapa; // Verifique se o seu pacote é exatamente esse

public class Ponto {
    private String nome;
    private String distancia;

    public Ponto(String nome, String distancia) {
        this.nome = nome;
        this.distancia = distancia;
    }

    public String getNome() { return nome; }
    public String getDistancia() { return distancia; }
}