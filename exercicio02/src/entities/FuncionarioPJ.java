package entities;

import java.math.BigDecimal;

public class FuncionarioPJ extends Funcionario{
    private BigDecimal valorPorHora;
    private BigDecimal horasTrabalhadas;

    public FuncionarioPJ(String nome, String cpf, BigDecimal valorPorHora, BigDecimal horasTrabalhadas) {
        super(nome, cpf);
        this.valorPorHora = valorPorHora;
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public BigDecimal getValorPorHora() {
        return valorPorHora;
    }


    public BigDecimal getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

   @Override
    public Double calcularSalario() {
        return  valorPorHora.doubleValue() * horasTrabalhadas.doubleValue();

   }

    @Override
    public String toString() {
        return "Nome: " + nome +
        "Salário: " + calcularSalario();
    }
}
