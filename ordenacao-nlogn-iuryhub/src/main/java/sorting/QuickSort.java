package sorting;
import java.util.Arrays;

public class QuickSort {

  
  /*
     A mediana de uma sequência de tamanho ímpar é o valor que divide uma sequência ao meio, isto é, 
     metado dos valores são menores que ela, enquanto metade são maiores. Implemente o método abaixo
     que recebe uma sequência de tamanho ímpar e retorna a mediana dessa sequência.
  */
  public static int mediana(int[] v) {
    int[] valores = v.clone();
    Arrays.sort(valores);
    return valores[valores.length / 2];
  }

  /**
  * Implemente a versão do quick sort usando o particionamento Hoare, que está descrito
  * neste material: https://joaoarthurbm.github.io/eda/posts/particionamento-hoare/
  */
  public static void sort(int[] v, int ini, int fim) {
    if (ini < fim) {
      int p = particionamento(v, ini, fim);
      sort(v, ini, p - 1);
      sort(v, p + 1, fim);
    }
  }

  public static int particionamento(int[] v, int left, int right) {
    int pivot = medianaDeTres(v);
    int i = left;
    for (int j = left + 1; j <= right; j++) {
      if (v[j] <= pivot) {
        swap(v, ++i, j);
      }
    }
    swap(v, left, i);
    return i;
  }

  public static void swap(int[] v, int i, int j) {
    int temp = v[i];
    v[i] = v[j];
    v[j] = temp;
  }



  /**
  * Nós discutimos em sala de aula que uma tentativa para melhorar a escolha do pivot é
  * decidir usar o valores mediano (não média, cuidado) entre o primeiro elemento do array,
  * o elemento central e o último.

  * Implemente o método abaixo que retorna o valor que seria escolhido como pivot seguindo
  * a abordagem acima.
  * 
  * Interprete os testes para saber qual valor usar como elemento central para calcular a mediana de três.
  */
  public static int medianaDeTres(int[] v) {
    int[] valores = new int[] {v[0], v[v.length / 2], v[v.length - 1]};
    Arrays.sort(valores);
    return valores[1];

  }

}
