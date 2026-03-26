import entities.Estagiario;
import entities.Funcionario;
import entities.FuncionarioCLT;
import entities.FuncionarioPJ;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
    Funcionario[] equipe = {
         new FuncionarioCLT(6000.00, "Vitoria França", "834.678.390-89"),
         new FuncionarioPJ( "Elias Ramos", "834.732.148-70", new BigDecimal("300.5"), new BigDecimal("44.0")),
        new Estagiario(1800.55, "Carlos Henrique", "555-444-333-22") };


ImprimirFolha(equipe);

        }
    public static void ImprimirFolha(Funcionario[] equipe ) {
        System.out.println("Folha de pagamento     ");

for(Funcionario f : equipe) {
    System.out.println(f);
}


    }

}