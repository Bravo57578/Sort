package com.mycompany.sort;

public class InsertionSort implements Vetor.Ordenar{
    @Override
    public void ordenar(int[] vetor){
        int chave, j;
        System.out.println("Insertion Sort");
        Vetor.imprimir(vetor);
        for (int i = 1; i < vetor.length; i++) {
            chave = vetor[i];
            j = i - 1;
            while(j >= 0 && vetor[j] > chave){
                vetor[j+1] = vetor[j];
                j--;
            }
            vetor[j + 1] = chave;
            Vetor.imprimir(vetor);
        }
    }
}
