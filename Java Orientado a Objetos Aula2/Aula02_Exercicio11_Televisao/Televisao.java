
package Aula02_Exercicio11_Televisao;


public class Televisao {
    
    private int volume, canal;

    public Televisao(int volume, int canal) {
        this.volume = volume;
        this.canal = canal;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    public int getCanal() {
        return canal;
    }

    public void setCanal(int canal) {
        this.canal = canal;
    }
    
    public void aumentarVolume() {
        if (volume < 100) {
            volume++;
            
    }
    } 
     
    public void diminuirVolume() {
           if (volume > 0) {
                volume--;
      
           }
 
    }
           
           public void trocarCanal(int novoCanal) {
    canal = novoCanal;
}

            
        }
            


        
        
    
    

