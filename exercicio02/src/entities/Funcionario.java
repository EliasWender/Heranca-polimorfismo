package entities;

public abstract class Funcionario {
    protected String nome;
    private String cpf;

    public Funcionario(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }
     public abstract Double calcularSalario();


}
