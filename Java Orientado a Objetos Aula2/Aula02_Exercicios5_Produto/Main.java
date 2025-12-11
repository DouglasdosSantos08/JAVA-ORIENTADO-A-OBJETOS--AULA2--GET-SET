
package Aula02_Exercicios5_Produto;

public class Main {
    
    public static void main(String[] args) {
        
        Produto P1 = new Produto("Notebook", 3500, 15);

        System.out.println("\nInformações do Produto:");
        System.out.println("Nome: " + P1.getNome());
        System.out.println("Preço: " + P1.getPreco());
        System.out.println("Estoque: " + P1.getQuantidadeEmEstoque());

        boolean compra = P1.comprar(5);

        if (compra) {
            System.out.println("Compra realizada com sucesso!");
        } else {
            System.out.println("Não há estoque suficiente!");
        }

        System.out.println("Estoque atual: " + P1.getQuantidadeEmEstoque());
    }
}
