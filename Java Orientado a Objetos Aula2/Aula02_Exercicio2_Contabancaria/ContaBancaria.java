
package Aula02_Exercicio2_Contabancaria;

public class ContaBancaria {
   
    private String titular;
    private double numeroConta;
    private double saldo;
    private double deposito;
    private double sacado = 0;

    public ContaBancaria(String titular, double numeroConta, double saldo, double deposito) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = saldo;
        this.deposito = deposito;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(double numeroConta) {
        this.numeroConta = numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getDeposito() {
        return deposito;
    }

    public void setDeposito(double deposito) {
        this.deposito = deposito;
    }

    public double getSacado() {
        return sacado;
    }

    public void setSacado(double sacado) {
        this.sacado = sacado;
    }
    
    
    void depositar() {   
deposito = saldo + deposito; 
     }

     void sacar() {
  sacado = saldo + deposito - sacado;   
         
     }
         
    
    
}
