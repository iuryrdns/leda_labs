package sorting;
import java.util.*;

public class InsertionSort{

    /**
    * O array  está ordenado exceto pelo último elemento. Esse método
    * deve colocar o último elemento em sua posição.
    * Importante: seu algoritmo deve ser O(n).
    */
  
  public static void insereUltimoOrdenado(int[] v) {
    int i = v.length - 1;	    
	  while(i > 0 && v[i] < v[i - 1]) {
		  swap(v, i, i - 1);
		  i--;
	  }
  }
   
    /**
    * O array  está ordenado exceto pelo primeiro elemento. Esse método
    * deve colocar o primeiro elemento em sua posição. Ao final da execução,
    * v deve estar ordenado.
    * Importante: seu algoritmo deve ser O(n);
    */
  public static void inserePrimeiroOrdenado(int[] v) {
    int i = 0;
    while(i < v.length - 1 && v[i] > v[i + 1]) {
		  swap(v, i, i + 1);
		  i++;
    }  
  }

    /**
    * Ordena um array de inteiros utilizando o insertion sort.
    */ 

  public void sort(int[] v) {
    for(int i = 1; i < v.length; i ++) {
		  int j = i;
		  while(j > 0 && v[j] < v[j-1]) {
			  swap(v, j, j-1);
			  j--;
      }
    }
  }

    /**
    * Ordena um array de inteiros utilizando o insertion sort de maneira recursiva.
    * Pense que insertion sort são várias execuções da inserção ordenada e use
    * essa estratégia chamando recursivamente. 
    * Você não pode mudar a assinatura desse método, mas pode/deve criar outros
    * métodos para te auxiliar na recursão.
    */


  public static void sortRecursivo(int[] v) {
    sortRecursivoHelper(v, v.length);
  }
    
  private static void sortRecursivoHelper(int[] v, int inicio) {
    if(inicio <= 1) {
      return;
    }
    sortRecursivoHelper(v, inicio - 1);
    int i = inicio - 1;
    while(i > 0 && v[i] < v[i - 1]) {
      swap(v, i, i - 1);
      i--;
    }
  }
  public static void swap(int[] v, int i, int j) {
    int pointer = v[i];
    v[i] = v[j];
    v[j] = pointer;
  }
}


