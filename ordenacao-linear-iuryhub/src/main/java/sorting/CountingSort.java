package sorting;
import java.util.*;
public class CountingSort {
   
  
	public static void main(String[] args) {
	    CountingSort count = new CountingSort();
	    int[] i = new int[]{7,10,3,2,4,2,6,5,2,1,-5};
	    //int[] j = count.zeroCountingSort(i, 10);
	    System.out.println(Arrays.toString(count.negativosCountingSort(i, 10)));
	  }
	/**
  * Implemente a versão clássica do counting sort que vimos em sala de aula. Você pode
  * criar métodos auxiliares se precisar.
  */
  public int[] classicCountingSort(int[] a, int k) {
    int[] c = new int[k];
    for(int i = 0; i < a.length; i ++) {
      c[a[i]-1] ++; 
    }
    for(int j = 1; j < c.length; j ++) {
      c[j] = c[j] += c[j-1];
    }
    int[] b = new int[a.length];
    for(int l = a.length - 1; l >= 0; l --) {
      b[c[a[l] - 1] - 1] = a[l];
      c[a[l] - 1] -= 1;
    }
    return b;
  }

  /**
  * Implemente uma versão do counting sort que aceita valor 0 na coleção original.
  */
  public int[] zeroCountingSort(int[] a, int k) {
    int[] c = new int[k + 1];
    for(int i = 0; i < a.length; i ++) {
      c[a[i]] ++; 
    }
    for(int j = 1; j <= k; j ++) {
      c[j] += c[j-1];
    }
    int[] b = new int[a.length];
    for (int l = a.length - 1; l >= 0; l --) {
      b[c[a[l]] - 1] = a[l];
      c[a[l]] --;
    }
    return b;
  }

  /**
  * Implemente uma versão do counting sort que aceita valores negativos na coleção original. Você
  * vai precisar identificar o menor elemento do array. FAça isso no início do método.
  */
  public int[] negativosCountingSort(int[] v, int k) {
    int min = 0;
    for(int n : v) {
      if(n < min) min = n;
    }
    int[] c = new int[k - min + 1]; 
    for(int i = 0; i < v.length; i ++) {
      c[v[i] - min] ++; 
    }
    for(int j = 1; j < c.length; j ++) {
      c[j] += c[j-1];
    }
    int[] b = new int[v.length];
    for (int l = v.length - 1; l >= 0; l --) {
      b[c[v[l] - min] - 1] = v[l];
      c[v[l] - min] --;
    }
    return b;
  }
}
