
package Aula02_Exercicio3_Carro;


public class Carro {
    
     private String marca, modelo;
    private int ano;
    private boolean ligado;

    public Carro(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.setLigado (false);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public boolean getLigado() {
        return ligado;
    }

    public void setLigado(boolean ligado) {
        this.ligado = ligado;
    }
    
  void desligar() {
      if (ligado) {
          ligado = false;
          System.out.println("O carro foi desligado, Tranque seu carro");
          
      }
      
  }  
    
     void ligar() {
      if (!ligado) {
          ligado = true;
                  System.out.println("O carro foi ligado coloque o cinto. ");
      }
      
      
  }
   
    
}
