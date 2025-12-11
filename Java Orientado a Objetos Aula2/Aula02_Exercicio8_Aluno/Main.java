
package Aula02_Exercicio8_Aluno;


public class Main {
    public static void main(String[] args) {

        double[] notasAluno = { 8.0, 7.5, 9.0 };

        Aluno aluno1 = new Aluno("Douglas", "2025001", notasAluno);

        System.out.println("Nome: " + aluno1.getNome());
        System.out.println("Matrícula: " + aluno1.getMatricula());
        System.out.println("Média: " + aluno1.calcularMedia());
    }
}
