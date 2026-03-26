package entities;

public class Moto extends Veiculo{
    private Integer numeroDeRodas;
    public Moto(
                Integer numeroDeRodas, String marca, String modelo, Integer velocidadeMaxima) {
        super(marca, modelo, velocidadeMaxima);
        this.numeroDeRodas = numeroDeRodas;
    }

        @Override
               public void moverSe() {
            System.out.println("Moto se movendo...");


    }


}
