package com.mycompany.sort;

public class BubbleSort implements Vetor.Ordenar {
    @Override
    public void ordenar(int[] vetor){
        int bolha;
        System.out.println("Bubble Sort");
        Vetor.imprimir(vetor);        
        for (int i = 0; i < vetor.length - 1; i++) {
            for(int j = 0; j < vetor.length - 1 - i; j++){
                if(vetor[j + 1] < vetor[j]){
                    bolha = vetor[j];
                    vetor[j] = vetor[j+1];
                    vetor[j+1] = bolha;
                    Vetor.imprimir(vetor);
                }
            }
        }        
    }
}