
package Aula02_Exercicio16_Avião;

public class Main {
    public static void main(String[] args) {
        
         Aviao Av = new Aviao ("Airbus A350", 60, 900);

       System.out.println("Modelo do Avião: " + Av.getModelo());
        System.out.println("Capacidade de Passageiros: " + Av.getCapacidadePassageiros());
        System.out.println("VelocidadeMáxima: " + Av.getVelocidadeMaxima() + "KM");
        
        
    }
}
