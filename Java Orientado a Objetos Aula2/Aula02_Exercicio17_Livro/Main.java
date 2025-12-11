
package Aula02_Exercicio17_Livro;


public class Main {
    public static void main(String[] args) {

        // Usando o construtor com título e autor
        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis");

        // Usando o construtor com título, autor e ano
        Livro livro2 = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", 1954);

        // Exibindo os livros
        System.out.println("Livro 1:");
        System.out.println("Título: " + livro1.getTitulo());
        System.out.println("Autor: " + livro1.getAutor());
   
        
        System.out.println("\nLivro 2:");
        System.out.println("Título: " + livro2.getTitulo());
        System.out.println("Autor: " + livro2.getAutor());
        System.out.println("Ano de Publicação: " + livro2.getAnoPublicacao());
    }
}
