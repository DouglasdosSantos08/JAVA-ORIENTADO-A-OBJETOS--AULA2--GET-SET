
package Aula02_Exercicio3_Carro;

public class Main {
    
    public static void main(String[] args) {
        
         Carro c1 = new Carro ("Honda", "Civic", 2024);
   c1.setLigado(true);
         
         
 System.out.println("\nInformações do Carro: ");
        System.out.println("");
        System.out.println(" marca do carro: " +c1.getMarca());
        System.out.println(" modelo do carro: " +c1.getModelo());
        System.out.println(" Ano: " +c1.getAno());
        System.out.println(" Estado do Carro: " +c1.getLigado());
        
        
        
    }
    
}