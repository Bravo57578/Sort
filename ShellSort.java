package com.mycompany.sort;

public class ShellSort implements Vetor.Ordenar {    
    @Override
    public void ordenar(int[] vetor){
        int gap = vetor.length/2;
        int troca, concha;
        System.out.println("Shell Sort");
        Vetor.imprimir(vetor);
        while(gap > 0){
            for (int i = gap; i < vetor.length ; i++) {
                troca = vetor[i];
                concha = i;
                while(concha >= gap && vetor[concha - gap] > troca){
                    vetor[concha] = vetor[concha - gap];
                    concha -= gap;
                }
                vetor[concha] = troca;
                Vetor.imprimir(vetor);
            }
            gap /= 2;
        }
    }    
}