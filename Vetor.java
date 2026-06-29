package com.mycompany.sort;

public class Vetor {
    //Atributos
    private final int[] vetor;
    //Constructor
    public Vetor(int tamanho){
        vetor = new int [tamanho];
        for(int i = 0; i < vetor.length; i++){
            vetor[i] = (int)(Math.random()*100);
        }
    }   
    //Imprimir
    public static void imprimir(int[] vetor){
        for(int i = 0;i < vetor.length; i++){
            System.out.printf(vetor[i]+" ");
        }
        System.out.println();
    }
    //Interface Ordenar
    public interface Ordenar{
        void ordenar(int[] vetor);        
    }
    //Getter
    public int[] getVetor(){
        return vetor;
    }  
}  
