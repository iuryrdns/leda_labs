import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class InsertionSortTest {

    @Test
    public void testInsertionSortBasico() {
        int[] array = {5, 2, 8, 1, 9};
        InsertionSort sorter = new InsertionSort();
        int trocas = sorter.insertionSort(array);
        assertArrayEquals(new int[]{1, 2, 5, 8, 9}, array);
        assertTrue(trocas > 0);
    }

    @Test
    public void testInsertionSortOrdenado() {
        int[] array = {1, 2, 3, 4, 5};
        InsertionSort sorter = new InsertionSort();
        int trocas = sorter.insertionSort(array);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, array);
        assertEquals(0, trocas); // Nenhuma troca se já estiver ordenado
    }

    @Test
    public void testInsertionSortInvertido() {
        int[] array = {5, 4, 3, 2, 1};
        InsertionSort sorter = new InsertionSort();
        int trocas = sorter.insertionSort(array);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, array);
        assertTrue(trocas > 0);
    }

    @Test
    public void testInsertionSortVazio() {
        int[] array = {};
        InsertionSort sorter = new InsertionSort();
        int trocas = sorter.insertionSort(array);
        assertArrayEquals(new int[]{}, array);
        assertEquals(0, trocas);
    }

    @Test
    public void testInsertionSortUmElemento() {
        int[] array = {10};
        InsertionSort sorter = new InsertionSort();
        int trocas = sorter.insertionSort(array);
        assertArrayEquals(new int[]{10}, array);
        assertEquals(0, trocas);
    }
}