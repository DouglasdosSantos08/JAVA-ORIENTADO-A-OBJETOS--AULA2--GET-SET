
package Aula02_Exercicio17_Livro;


public class Livro {

    private String titulo;
    private String autor;
    private int anoPublicacao;

    
    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;

    }

   
    public Livro(String titulo, String autor, int anoPublicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
    }

  
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }
}
