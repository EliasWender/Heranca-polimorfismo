
import entities.Carro;
import entities.Moto;
import entities.Veiculo;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {


            List<Veiculo> veiculos = new ArrayList<>();
        Moto moto = new Moto(2, "honda", "cg160", 180);
        Carro carro = new Carro("Hyundai", "Hb20", 210, 4);
        veiculos.add(moto);
        veiculos.add(carro);

for(Veiculo v : veiculos) {
    v.moverSe();
}
    }
}