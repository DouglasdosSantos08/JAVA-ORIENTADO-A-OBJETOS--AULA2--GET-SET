
package Aula02_Exercicio07_Circulo;

public class Main {
    public static void main(String[] args) {

        Circulo c1 = new Circulo(4.0);

        System.out.println("Raio: " + c1.getRaio());
        System.out.println("Área: " + c1.calcularArea());
        System.out.println("Circunferência: " + c1.calcularCircunferencia());
       
    }
}
