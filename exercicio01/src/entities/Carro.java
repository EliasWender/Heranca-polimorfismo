package entities;

public class Carro extends Veiculo {
    private Integer numeroDePortas;

    public Carro(String marca, String modelo, Integer velocidadeMaxima, Integer numeroDePortas) {
        super(marca, modelo, velocidadeMaxima);
        this.numeroDePortas = numeroDePortas;
    }

    @Override
    public void moverSe() {
        System.out.println("O carro está andando");
    }


}
