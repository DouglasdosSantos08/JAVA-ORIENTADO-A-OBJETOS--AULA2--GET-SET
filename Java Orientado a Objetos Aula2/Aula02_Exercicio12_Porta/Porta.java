
package Aula02_Exercicio12_Porta;


public class Porta {
    private boolean aberta;
    private String cor;
    
    public Porta(boolean aberta, String cor) {
        this.aberta = aberta;
        this.cor = cor;
    }


    public boolean isAberta() {
        return aberta;
    }

    public void setAberta(boolean aberta) {
        this.aberta = aberta;
    }

    // Getter e Setter de cor
    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    // Método abrir
    public void abrir() {
        this.aberta = true;
        System.out.println("A porta foi aberta.");
    }

    // Método fechar
    public void fechar() {
        this.aberta = false;
        System.out.println("A porta foi fechada.");
    }
}
