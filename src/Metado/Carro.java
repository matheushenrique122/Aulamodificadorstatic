package Metado;

public class Carro {
    private String nome;
    private double velocidadeMaxima;
    private static double velocidadelimite = 250;


    public Carro(String nome, double velocidadeMaxima) {
        this.nome = nome;
        this.velocidadeMaxima = velocidadeMaxima;
    }

    public void imprimir() {
        System.out.println("------------------");
        System.out.println(" Nome: " + this.nome);
        System.out.println(" Velocidade Maxima: " + this.velocidadeMaxima);
        System.out.println(" Velocidade Limite: " + Carro.velocidadelimite);
    }

    public static void setVelocidadelimite(double velocidadelimite) {
        Carro.velocidadelimite = velocidadelimite;
    }

    public static double getVelocidadeLimite() {
        return velocidadelimite;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getVelocidadeMaxima() {
        return velocidadeMaxima;
    }

    public void setVelocidadeMaxima(double velocidadeMaxima) {
        this.velocidadeMaxima = velocidadeMaxima;
    }
}
