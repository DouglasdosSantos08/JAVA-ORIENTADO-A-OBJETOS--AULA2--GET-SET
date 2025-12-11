
package Aula02_Exercicio2_Contabancaria;


public class Main {
    
    public static void main(String[] args) {
        
         ContaBancaria c1 = new ContaBancaria("Henrique", 2508, 260, 60);
   

  System.out.println("\nInformações do Titular: ");
        System.out.println("");
        System.out.println(" Nome do titular: " +c1.getTitular());
        System.out.println(" Número da Conta: " +c1.getNumeroConta());
        System.out.println(" Saldo: " +c1.getSaldo());
        System.out.println(" Deposito: " +c1.getDeposito());
        
        
        
    }
    
}