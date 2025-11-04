public class TernarySearch {

    public int buscaTernaria(int[] array, int elemento) {
        if()
    }

    private int aux(int[] array, int ini, int fim, int e) {
      if(ini > fim) {
        return -1;
      }
      if(e == array[ini] || e == array[fim]) {
        return 1;
      }
      int meio = ini + (fim - ini) / 2;
      if(array[meio] < e) {
        return 1 + aux(array, meio + 1, fim, e);
      }
      else {
        return 1 + aux(array, ini ,meio - 1, e);
      }

    }
}
