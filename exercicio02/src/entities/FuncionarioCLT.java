package entities;

public class FuncionarioCLT extends Funcionario{
    private Double salarioFixo;
    public FuncionarioCLT(Double salarioFixo, String nome, String cpf) {
        super(nome, cpf);
        this.salarioFixo = salarioFixo;


    }

    public Double getSalarioFixo() {
        return salarioFixo;
    }

    public void setSalarioFixo(Double salarioFixo) {
        this.salarioFixo = salarioFixo;
    }
    @Override
    public Double calcularSalario() {
        return salarioFixo;
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
                "Salario: " + calcularSalario();
    }
}
