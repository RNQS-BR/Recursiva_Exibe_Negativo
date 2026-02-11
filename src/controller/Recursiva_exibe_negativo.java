package controller;

public class Recursiva_exibe_negativo {
  public Recursiva_exibe_negativo(){
   super();  
 }
  public int exibe_negativo(int[] vet, int indice, int num_negativo){
    if(indice > 9){
       return num_negativo;
   }else{
        if(vet[indice]>0){
            return exibe_negativo(vet, indice+1, num_negativo);
        }else{
            return exibe_negativo(vet, indice+1, num_negativo+1);
        }
    }
  }
}
