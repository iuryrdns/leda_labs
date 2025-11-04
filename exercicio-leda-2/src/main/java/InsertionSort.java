public class InsertionSort {

    public int insertionSort(int[] array) {
        int trocas = 0;
        // Implemente aqui
        return trocas;
    }

    private void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}