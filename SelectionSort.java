package com.mycompany.sort;

public class SelectionSort implements Vetor.Ordenar {
    @Override
    public void ordenar(int[] vetor){
        int pos, trocar;
        System.out.println("Selection Sort");
        Vetor.imprimir(vetor);
        for (int i = 0; i < vetor.length - 1; i++) {
            pos = i;
            for (int j = i+1; j < vetor.length; j++) {
                if(vetor[j] < vetor[pos]){
                    pos = j;
                }
            }
            if(pos != i){
                trocar = vetor[i];
                vetor[i] = vetor[pos];
                vetor[pos] = trocar;
                Vetor.imprimir(vetor);
            }
        }
    }
}
