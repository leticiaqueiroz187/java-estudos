class Aluno {

    private int id;
    private String nome;
    private String matricula;
    private String curso;
    private double nota1;
    private double nota2;

    public Aluno(int id, String nome, String matricula, String curso, double nota1, double nota2) {

        this.id = id;
        this.nome = nome;
        this.matricula = matricula;
        this.curso = curso;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public double calcularMedia() {
        return (nota1 + nota2) / 2;
    }
    public String verificarSituacao() {
        if (calcularMedia() >= 6.0) {
            return "Aprovado";
        }
        else {
            return "Reprovado";
        }
    }

    public void exibirDados() {
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Curso: " + curso);
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Média: " + calcularMedia());
        System.out.println("Situação: " + verificarSituacao());
    }
}

public class Main {

    public static void main(String[] args) {
        Aluno aluno1 = new Aluno(
                1,
                "Bruno tadashi",
                "20260584",
                "Ciência da computação",
                5.4,
                8.0
        );

        Aluno aluno2 = new Aluno(
                2,
                "Sandro feliz",
                "20267482",
                "Sistemas da informação",
                2.0,
                7.0
        );

        System.out.println("==== Dados do Aluno====");
        aluno1.exibirDados();

        System.out.println("\n====Dados do Aluno====");
        aluno2.exibirDados();

        /*o estado de um objeto são as informações que ele possui nos seus atributos, o objeto aluno1 representa
        o aluno Bruno, o estado desse objeto é formado pelas informações dela, id ,nome, matrícula, curso e notas.
        a média é de 6,7 então o aluno esta aprovado.

        o objeto aluno2 representa o aluno Sandro, ele também possui seus próprios dados, sua média é de 4,5 então
        a situação é de aluno reprovado.

        Cada objeto possui um estado diferente porque cada aluno tem valores de diferentes nos seus atributos, as notas
        são diferentes e de acordo com a média que é 6 o aluno 1 foi aprovado e o aluno 2 reprovado.
        */
    }
}