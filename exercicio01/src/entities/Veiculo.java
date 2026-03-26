package entities;

public abstract class Veiculo {
    private String marca;
    private String modelo;
    private Integer velocidadeMaxima;

    public Veiculo(String marca, String modelo, Integer velocidadeMaxima) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidadeMaxima = velocidadeMaxima;
    }

    public abstract void moverSe();
}
