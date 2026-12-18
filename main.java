import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Pessoa> pessoas = new ArrayList<>();

        pessoas.add(new Aluno(
            1,
            "Leticia Queiroz",
            "leticia@email.com",
            "20261234",
            8.5,
            9.0
        ));

        pessoas.add(new Professor(
            2,
            "Jose Souza",
            "jose@email.com",
            "Programação Orientada a Objetos",
            4500.00
        ));

        pessoas.add(new Administrativo(
            3,
            "Maria Silva",
            "maria@email.com",
            "Secretária",
            2500.00,
            10
        ));

        pessoas.add(new Administrativo(
            4,
            "João Santos",
            "joao@email.com",
            "Técnico Administrativo",
            3000.00,
            5
        ));

        System.out.println("====== RELATÓRIO GERAL DA INSTITUIÇÃO ======");

        for (Pessoa pessoa : pessoas) {
            pessoa.exibirDadosCompleto();
        }
    }
}

abstract class Pessoa {
    private int id;
    private String nome;
    private String email;

    public Pessoa(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public void exibirDados() {
        System.out.println("ID : " + id);
        System.out.println("Nome : " + nome);
        System.out.println("E-mail: " + email);
    }

    public abstract void exibirDadosCompleto();
}

class Aluno extends Pessoa {
    private String matricula;
    private double nota1, nota2;

    public Aluno(int id, String nome, String email,
                 String matricula, double nota1, double nota2) {
        super(id, nome, email);
        this.matricula = matricula;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public double calcularMedia() {
        return (nota1 + nota2) / 2;
    }

    @Override
    public void exibirDadosCompleto() {
        System.out.println("\n----------------------------------");
        System.out.println(" DADOS DO ALUNO ");
        System.out.println("----------------------------------");
        exibirDados();
        System.out.println("Matrícula: " + matricula);
        System.out.println("Média : " + calcularMedia());
    }
}

class Professor extends Pessoa {
    private String disciplina;
    private double salario;

    public Professor(int id, String nome, String email,
                     String disciplina, double salario) {
        super(id, nome, email);
        this.disciplina = disciplina;
        this.salario = salario;
    }

    @Override
    public void exibirDadosCompleto() {
        System.out.println("\n----------------------------------");
        System.out.println(" DADOS DO PROFESSOR ");
        System.out.println("----------------------------------");
        exibirDados();
        System.out.println("Disciplina: " + disciplina);
        System.out.printf("Salário : R$ %.2f\n", salario);
    }
}

class Administrativo extends Pessoa {
    private String cargo;
    private double salarioBase;
    private int horasExtras;

    public Administrativo(int id, String nome, String email,
                           String cargo, double salarioBase, int horasExtras) {
        super(id, nome, email);
        this.cargo = cargo;
        this.salarioBase = salarioBase;
        this.horasExtras = horasExtras;
    }

    public double calcularSalarioFinal() {
        return salarioBase + (horasExtras * 35.00);
    }

    @Override
    public void exibirDadosCompleto() {
        System.out.println("\n----------------------------------");
        System.out.println(" DADOS DO ADMINISTRATIVO ");
        System.out.println("----------------------------------");
        exibirDados();
        System.out.println("Cargo: " + cargo);
        System.out.println("Horas Extras: " + horasExtras);
        System.out.printf("Salário Final: R$ %.2f\n", calcularSalarioFinal());
    }
}