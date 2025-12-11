
package Aula02_Exercicio4_Livro;

public class Livro {
    
      private String titulo, autor;
    private int anoPublicado;
    private boolean empresta, devolve, disponivel;

    public Livro(String titulo, String autor, int anoPublicado) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicado = anoPublicado;
        this.disponivel = (false);
//        this.empresta = false;
//        this.devolve = false;
    }
    
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnoPublicado() {
        return anoPublicado;
    }

    public void setAnoPublicado(int anoPublicado) {
        this.anoPublicado = anoPublicado;
    }

    public boolean getDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public boolean isEmprestar() {
        return empresta;
    }

    public void setEmprestar(boolean emprestar) {
        this.empresta = emprestar;
    }

    public boolean isDevolver() {
        return devolve;
    }

    public void setDevolver(boolean devolver) {
        this.devolve = devolver;
        
        
        
        
        
    }
    
     void emprestar() {
      if (empresta) {
          empresta = false;
          System.out.println("seu livro foi emprestado");
          
      }
     }
      
    void devolver() { 
      if (!devolve) {
          devolve = true;
                  System.out.println("você devolveu seu livro");
      
                  
      }
      }
     
     }

