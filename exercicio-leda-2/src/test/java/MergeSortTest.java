import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MergeSortTest {

    @Test
    public void testMergeSortBasico() {
        int[] array = {5, 2, 8, 1, 9};
        MergeSort sorter = new MergeSort();
        long inversions = sorter.mergeSort(array);
        assertArrayEquals(new int[]{1, 2, 5, 8, 9}, array);
        assertEquals(5, inversions); // Exemplo: (5,2), (5,1), (2,1), (8,1), (8,?) (9,?) - precisa calcular
    }

    @Test
    public void testMergeSortOrdenado() {
        int[] array = {1, 2, 3, 4, 5};
        MergeSort sorter = new MergeSort();
        long inversions = sorter.mergeSort(array);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, array);
        assertEquals(0, inversions);
    }

    @Test
    public void testMergeSortInvertido() {
        int[] array = {5, 4, 3, 2, 1};
        MergeSort sorter = new MergeSort();
        long inversions = sorter.mergeSort(array);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, array);
        assertEquals(10, inversions); // (5,4), (5,3), (5,2), (5,1), (4,3), (4,2), (4,1), (3,2), (3,1), (2,1)
    }

    @Test
    public void testMergeSortVazio() {
        int[] array = {};
        MergeSort sorter = new MergeSort();
        long inversions = sorter.mergeSort(array);
        assertArrayEquals(new int[]{}, array);
        assertEquals(0, inversions);
    }

    @Test
    public void testMergeSortUmElemento() {
        int[] array = {10};
        MergeSort sorter = new MergeSort();
        long inversions = sorter.mergeSort(array);
        assertArrayEquals(new int[]{10}, array);
        assertEquals(0, inversions);
    }
}