package sorting;
import java.util.*;

public class MergeSort {

    /**
    * Implemente o método abaixo, que recebe dois arrays ordenados em forma crescente
    * e retorna um novo array também ordenado em forma crescente.
    */
  public int[] mergeOrdenadosCrescente(int[] a, int[] b) {
    int[] auxiliar = new int[a.length + b.length];
    
    int i = 0;
    int j = 0;
    int k = 0;

    while(i < a.length && j < b.length) {
      if(a[i] <= b[j]) auxiliar[k++] = a[i++];
      else auxiliar[k++] = b[j++];
    }

    while(i < a.length) {
      auxiliar[k++] = a[i++];
    }
    
    while(j < b.length) {
      auxiliar[k++] = b[j++];
    }

    return auxiliar;
  }
    
    /**
    * Implemente o método abaixo, que recebe dois arrays ordenados em forma decrescente
    * e retorna um novo array ordenado em forma crescente.
    */
  public int[] mergeOrdenadosDecrescente(int[] a, int[] b) {
    int[] auxiliar = new int[a.length + b.length];
    
    int i = a.length - 1;
    int j = b.length - 1;
    int k = 0;

    while(i >= 0 && j >= 0) {
      if(a[i] <= b[j]) auxiliar[k++] = a[i--];
      else auxiliar[k++] = b[j--];
    }

    while(i >= 0) {
      auxiliar[k++] = a[i--];
    }
    
    while(j >= 0) {
      auxiliar[k++] = b[j--];
    }

    return auxiliar;

  }
   
    /**
    * Implemente o método abaixo, que recebe dois arrays: a, ordenado em forma crescente e b, ordenado
    * em forma descrescente. Seu método deve retornar um array ordenado em forma crescente.
    */
  public int[] mergeOrdenadosDistintos(int[] a, int[] b) {
    int[] auxiliar = new int[a.length + b.length];
    
    int i = 0;
    int j = b.length - 1;
    int k = 0;

    while(i < a.length && j >= 0) {
      if(a[i] <= b[j]) auxiliar[k++] = a[i++];
      else auxiliar[k++] = b[j--];
    }

    while(i < a.length) {
      auxiliar[k++] = a[i++];
    }
    
    while(j >= 0) {
      auxiliar[k++] = b[j--];
    }

    return auxiliar;


  }
   
    /**
    * Implemente a versão clássica do merge sort que vimos em sala de aula. Você pode
    * criar métodos auxiliares se precisar.
    */
  public void sort(int[] v, int ini, int fim) {
    if(ini < fim) {
      int meio = (ini + fim) / 2;
      sort(v, ini, meio);
      sort(v, meio + 1, fim);
      merge(v, ini, meio, fim);
    }
  }

  public void merge(int[] v, int ini, int meio, int fim) {
    int[] auxiliar = new int[fim - ini + 1];
    int i = ini;
    int j = meio + 1;
    int k = 0;

    while(i <= meio && j <= fim) {
      if(v[i] <= v[j]) auxiliar[k++] = v[i++];
      else auxiliar[k++] = v[j++];
    }

    while(i <= meio) {
      auxiliar[k++] = v[i++];
    }
    
    while(j <= fim) {
      auxiliar[k++] = v[j++];
    }

    for(int l = 0; l < auxiliar.length; l++) {
      v[ini + l] = auxiliar[l];
    }
  }

  public static void main(String[] args) {
    MergeSort alg = new MergeSort();
    int[] v = new int[]{10,9,8,7,6,5,4,3,2,1};
    alg.sort(v, 0, v.length - 1);
    System.out.println(Arrays.toString(v));
  }
}
