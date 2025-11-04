package sorting;
import java.util.*;

public class SelectionSort {


    /**
     * Ordena um array de inteiros utilizando o selection sort.
     */ 
  public static void sort(int[] v) {
    for (int i = 0; i < v.length - 1; i++) {
            int idmenor = i;
            for (int j = i + 1; j < v.length; j++) {
                if (v[j] < v[idmenor]) {
                    idmenor = j;
                }
            }
            swap(v, i, idmenor);
        }
  }

    /**
     * Ordena um array de inteiros utilizando o selection sort de maneira recursiva.
     */ 
  
  public static void sortRecursivo(int[] v, int inicio) {
    if (inicio >= v.length - 1) {
      return;
    }
    int idmenor = inicio;
    for (int j = inicio + 1; j < v.length; j++) {
        if (v[j] < v[idmenor]) {
            idmenor = j;
        }
    }
    swap(v, inicio, idmenor);
    sortRecursivo(v, inicio + 1);
  }

  public static void swap(int[] v, int i, int j) {
    int pointer = v[i];
    v[i] = v[j];
    v[j] = pointer;
  }

}
