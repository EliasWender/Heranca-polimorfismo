package entities;

public class Estagiario extends Funcionario{
    private Double bolsaFixa;
    public Estagiario( Double bolsaFixa,
            String nome, String cpf) {
        super(nome, cpf);
        this.bolsaFixa = bolsaFixa;
    }

    public Double getBolsaFixa() {
        return bolsaFixa;
    }

    @Override
    public Double calcularSalario() {
        return getBolsaFixa();
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
                "Salário: " + calcularSalario();
    }
}
