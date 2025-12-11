
package Aula02_Exercicio09_Funcionario;

public class main {
    public static void main(String[] args) {

        Funcionario f1 = new Funcionario("Douglas", 2500.00, "TI");

        System.out.println("Salário antes do aumento: " + f1.getSalario());

        f1.aumentarSalario(10);
        System.out.println("Salário depois do aumento: " + f1.getSalario());
    }
}
