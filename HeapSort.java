package com.mycompany.sort;

public class HeapSort implements Vetor.Ordenar {
    
    @Override
    public void ordenar(int[] vetor){
        int n = vetor.length, trocar;
        Vetor.imprimir(vetor);
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(vetor, n, i);
        }        
        for (int i = n - 1; i > 0; i--) {
            trocar = vetor[0];
            vetor[0] = vetor[i];
            vetor[i] = trocar;
            Vetor.imprimir(vetor);            
            heapify(vetor, i, 0);
        }        
    }
    
    private void heapify(int[] vetor, int n, int i){
        int raiz = i, galho_esquerdo = 2*i + 1, galho_direito = 2*i + 2, trocar;
        if(galho_esquerdo < n && vetor[galho_esquerdo] > vetor[raiz]){
            raiz = galho_esquerdo;
        }
        if (galho_direito < n && vetor[galho_direito] > vetor[raiz]) {
            raiz = galho_direito;
        }
        if(raiz != i){
            trocar = vetor[i];
            vetor[i] = vetor[raiz];
            vetor[raiz] = trocar;
            Vetor.imprimir(vetor);
            heapify(vetor, n, raiz);
        }
    }
}
