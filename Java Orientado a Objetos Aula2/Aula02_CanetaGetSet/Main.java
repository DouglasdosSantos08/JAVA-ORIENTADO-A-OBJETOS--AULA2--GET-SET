
package Aula02_CanetaGetSet;


public class Main {
    
    public static void main(String[] args) {
        
       Caneta c1 = new Caneta ("Bic","azul",0.5);
       c1.setModelo("Pilot");
       c1.setCor("Vermelho");
       c1.setPonta(2.0);
       c1.setTampada(false);
       
       c1.status();
       
    }
    
}
