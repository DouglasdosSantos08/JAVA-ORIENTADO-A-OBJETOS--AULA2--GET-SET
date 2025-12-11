
package Aula02_Exercicio13_Animal;


public class Animal {
    
    private String nome, Especie;

    public Animal(String nome, String Especie) {
        this.nome = nome;
        this.Especie = Especie;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecie() {
        return Especie;
    }

    public void setEspecie(String Especie) {
        this.Especie = Especie;
    }
    
}
