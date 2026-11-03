package main.java.br.ufscar.web.model;

public class Empregado {
    private final int id;
    private final String nome;
    private final String cargo;
    private final double salario;

    // Usado quando o empregado ainda não foi persistido.
    public Empregado(String nome, String cargo, double salario) {
        this(0, nome, cargo, salario);
    }

    // Usado quando o empregado foi recuperado do banco.
    public Empregado(int id, String nome, String cargo, double salario) {
        this.id = id;
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getCargo() { return cargo; }
    public double getSalario() { return salario; }
}
