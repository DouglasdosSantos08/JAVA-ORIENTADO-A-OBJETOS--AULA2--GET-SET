
package Aula02_Exercicio12_Porta;


public class Main {
    public static void main(String[] args) {

        // Criando uma porta fechada e azul
        Porta porta1 = new Porta(false, "Azul");

        System.out.println("Cor da porta: " + porta1.getCor());
        System.out.println("Está aberta? " + porta1.isAberta());


  
        porta1.fechar();

  
      
    }
}
