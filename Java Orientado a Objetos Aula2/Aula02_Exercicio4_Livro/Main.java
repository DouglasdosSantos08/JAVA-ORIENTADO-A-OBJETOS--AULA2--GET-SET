package Aula02_Exercicio4_Livro;

public class Main {

    public static void main(String[] args) {

        Livro L1 = new Livro("Dragon Ball", "Akira Toriyama", 1993);
        L1.setDisponivel(true);
       // L1.devolver();
        L1.emprestar();
        
        
        System.out.println("\nInformações do Livro: ");
        System.out.println("");
        System.out.println(" o Titulo do Livro é: " + L1.getTitulo());
        System.out.println("  o Autor do livro é: " + L1.getAutor());
        System.out.println(" o Ano Publicado é: " + L1.getAnoPublicado());
        System.out.println("o Livro está Disponivel? " + L1.getDisponivel());

    }

}
