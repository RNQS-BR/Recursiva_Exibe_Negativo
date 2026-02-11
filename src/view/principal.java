package view;
import controller.Recursiva_exibe_negativo;
public class principal {
   public static void main(String[] args){
    Recursiva_exibe_negativo ren = new Recursiva_exibe_negativo();
    int vet[] = {13,-4,40,-65,-76,100,-99,67,12,43}; 
    int indice = 0;
    int num_negativo = 0;
    System.out.println(ren.exibe_negativo(vet, indice, num_negativo));
    
   }
   
}
