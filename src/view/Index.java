package view;

import MergeSort.MergeSort;
import QuickSort.QuickSort;
import bubblesort.BubbleSort;

public class Index {

	public static void main(String[] args) {
		BubbleSort bubble = new BubbleSort();
		MergeSort merge = new MergeSort();
		QuickSort quick = new QuickSort();
		
		int[] vetor = new int[1500];
		for (int i = 0; i < vetor.length; i++) {
		    vetor[i] = 1499 - i;
		}
		
		System.out.println("BubbleSort: ");
		double t1 = System.currentTimeMillis();
		vetor = bubble.bubbleSort(vetor);
		double t2 = System.currentTimeMillis();
		System.out.println("Tempo gasto: "+ (t2 - t1) / 1000 + "s");
		
		System.out.println("\n");
		
		System.out.println("MergeSort: ");
		t1 = System.currentTimeMillis();
		vetor = merge.mergeSort(vetor, 0, vetor.length - 1);
		t2 = System.currentTimeMillis();
		System.out.println("Tempo gasto: "+ (t2 - t1) / 1000 + "s");
		
		System.out.println("\n");
		
		System.out.println("QuickSort: ");
		t1 = System.currentTimeMillis();
		vetor = quick.quickSort(vetor, 0, vetor.length - 1);
		t2 = System.currentTimeMillis();
		System.out.println("Tempo gasto: "+ (t2 - t1) / 1000 + "s");
	}
}
