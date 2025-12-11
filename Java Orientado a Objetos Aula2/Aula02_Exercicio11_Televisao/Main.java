
package Aula02_Exercicio11_Televisao;


public class Main {
    public static void main(String[] args) {
        
        Televisao tv = new Televisao(30, 12);

       System.out.println("Volume inicial: " + tv.getVolume());
        System.out.println("Canal inicial: " + tv.getCanal());

        tv.aumentarVolume();
        tv.aumentarVolume();
        tv.diminuirVolume();

        tv.trocarCanal(12);

        System.out.println("\nVolume depois das alterações: " + tv.getVolume());
        System.out.println("Canal depois das alterações: " + tv.getCanal());
        
    }
}
