package com.mycompany.sort;

public class Sort {

    public static void main(String[] args) {
        
        int metodo = 7;
        Vetor vetor = new Vetor(6);
        Vetor.Ordenar algoritmo;        
        
        algoritmo = switch (metodo) {
            case 1 -> new BubbleSort();
            case 2 -> new SelectionSort();
            case 3 -> new InsertionSort();
            case 4 -> new ShellSort();
            case 5 -> new QuickSort();
            case 6 -> new MergeSort();
            default -> new HeapSort();
        };       
       algoritmo.ordenar(vetor.getVetor());
    }
}
