package com.mycompany.sort;

public class QuickSort implements Vetor.Ordenar {
    
    @Override
    public void ordenar(int[] vetor){
        System.out.println("Quick Sort");
        Vetor.imprimir(vetor);
        quickSort(vetor, 0, vetor.length - 1);
    }
    private void quickSort(int[] vetor, int inicio, int fim){
        if(inicio < fim){    
            int indice_pivot = dividir_conquistar(vetor, inicio, fim);
            quickSort(vetor, inicio, indice_pivot - 1);
            quickSort(vetor, indice_pivot + 1, fim);
        }
    }
    private int dividir_conquistar(int[] vetor, int inicio, int fim){
        int pivot = vetor[fim];
        int i = inicio - 1;
        for (int j = inicio; j < fim; j++) {
            if(vetor[j] < pivot){
                i++;
                trocar(vetor, i, j);
                Vetor.imprimir(vetor);
            }
        }
        trocar(vetor, i + 1, fim);
        Vetor.imprimir(vetor);
        return i + 1;
    }
    private void trocar(int[] vetor, int i, int j){
        int trocar = vetor[i];
        vetor[i] = vetor[j];
        vetor[j] = trocar;
    }
}
