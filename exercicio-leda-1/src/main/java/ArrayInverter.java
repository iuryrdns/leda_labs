public class ArrayInverter {

    public int inverteArray(int[] array, int inicio, int fim) {
      if(inicio >= fim) {
        return 0;
      }
      else {
        swap(array, inicio, fim);
        return 1 + inverteArray(array, inicio + 1, fim - 1);
      }
    }

    private void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
