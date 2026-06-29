package com.mycompany.sort;

public class MergeSort implements Vetor.Ordenar {
    
    @Override
    public void ordenar(int[] vetor){
        System.out.println("Merge Sort");
        Vetor.imprimir(vetor);
        mergesort(vetor, 0, vetor.length - 1);
    }
    
    private void mergesort(int[] vetor, int inicio, int fim){
        if(inicio < fim){
            int meio = (inicio + fim) / 2;
            mergesort(vetor, inicio, meio);
            mergesort(vetor, meio + 1, fim);
            merge(vetor, inicio, meio, fim);
            Vetor.imprimir(vetor);
        }
    }
    private void merge(int[] vetor, int inicio, int meio, int fim){
        int [] vetor_esquerda = new int[meio - inicio + 1];
        int [] vetor_direita = new int[fim - meio];
        int i = 0, j = 0, k = inicio;
        
        for (int l = 0; l < vetor_esquerda.length; l++) {
            vetor_esquerda[l] = vetor[inicio + l];
        }
        
        for (int l = 0; l < vetor_direita.length; l++) {
            vetor_direita[l] = vetor[meio + l + 1];
        }
        
        while(i < vetor_esquerda.length && j < vetor_direita.length){
            if(vetor_esquerda[i] <= vetor_direita[j]){
                vetor[k] = vetor_esquerda[i];
                i++;                
            }else{
                vetor[k] = vetor_direita[j];
                j++;                
            }
            k++;
        }
        
        while(i < vetor_esquerda.length){
            vetor[k] = vetor_esquerda[i];
            i++;
            k++;
        }
        
        while(j < vetor_direita.length){
            vetor[k] = vetor_direita[j];
            j++;
            k++;
        }

    }
   
}
