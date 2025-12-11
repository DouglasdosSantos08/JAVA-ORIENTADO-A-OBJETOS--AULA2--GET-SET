
package Aula02_CanetaGetSet;

public class Caneta {

    private String modelo, cor;
    private double ponta;
    private boolean tampada;

    // Construtor 1
    public Caneta(String modelo, String cor, double ponta) {
        this.modelo = modelo;
        this.cor = cor;
        this.ponta = ponta;
        this.tampada = true; // já tampa ao criar
    }

    // Construtor 2 (sobrecarga)
    public Caneta(String modelo, String cor, double ponta, boolean tampada) {
        this.modelo = modelo;
        this.cor = cor;
        this.ponta = ponta;
        this.tampada = tampada;
    }

    public void status() {
        System.out.println("INFORMAÇÕES SOBRE A CANETA:");
        System.out.println("Modelo: " + getModelo());
        System.out.println("Ponta: " + getPonta());
        System.out.println("Cor: " + getCor());
        System.out.println("A caneta está tampada? " + isTampada());
    }

    // GETTERS E SETTERS

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public double getPonta() {
        return ponta;
    }

    public void setPonta(double ponta) {
        this.ponta = ponta;
    }

    public boolean isTampada() {
        return tampada;
    }

    public void setTampada(boolean tampada) {
        this.tampada = tampada;
    }
}
