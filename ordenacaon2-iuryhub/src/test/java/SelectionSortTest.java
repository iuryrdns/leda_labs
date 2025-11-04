import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import sorting.SelectionSort;

public class SelectionSortTest {

    @Test
    public void testSortIterativo() {
        int[] v1 = {5, 1, 4, 2, 8};
        int[] esperado1 = {1, 2, 4, 5, 8};
        SelectionSort.sort(v1);
        assertArrayEquals(esperado1, v1);

        int[] v2 = {20, 18, 12, 8, 5, -2};
        int[] esperado2 = {-2, 5, 8, 12, 18, 20};
        SelectionSort.sort(v2);
        assertArrayEquals(esperado2, v2);

        int[] v3 = {1, 2, 3, 4, 5, 6};
        int[] esperado3 = {1, 2, 3, 4, 5, 6};
        SelectionSort.sort(v3);
        assertArrayEquals(esperado3, v3);

        int[] v4 = {5, 8, 5, 2, 8, 2};
        int[] esperado4 = {2, 2, 5, 5, 8, 8};
        SelectionSort.sort(v4);
        assertArrayEquals(esperado4, v4);

        int[] v5 = {7, 7, 7, 7, 7};
        int[] esperado5 = {7, 7, 7, 7, 7};
        SelectionSort.sort(v5);
        assertArrayEquals(esperado5, v5);

        int[] v6 = {10};
        int[] esperado6 = {10};
        SelectionSort.sort(v6);
        assertArrayEquals(esperado6, v6);

        int[] v7 = {};
        int[] esperado7 = {};
        SelectionSort.sort(v7);
        assertArrayEquals(esperado7, v7);
    }

    @Test
    public void testSortRecursivo() {
        int[] v1 = {5, 1, 4, 2, 8};
        int[] esperado1 = {1, 2, 4, 5, 8};
        SelectionSort.sortRecursivo(v1, 0);
        assertArrayEquals(esperado1, v1);

        int[] v2 = {20, 18, 12, 8, 5, -2};
        int[] esperado2 = {-2, 5, 8, 12, 18, 20};
        SelectionSort.sortRecursivo(v2, 0);
        assertArrayEquals(esperado2, v2);

        int[] v3 = {1, 2, 3, 4, 5, 6};
        int[] esperado3 = {1, 2, 3, 4, 5, 6};
        SelectionSort.sortRecursivo(v3, 0);
        assertArrayEquals(esperado3, v3);

        int[] v4 = {5, 8, 5, 2, 8, 2};
        int[] esperado4 = {2, 2, 5, 5, 8, 8};
        SelectionSort.sortRecursivo(v4, 0);
        assertArrayEquals(esperado4, v4);

        int[] v5 = {7, 7, 7, 7, 7};
        int[] esperado5 = {7, 7, 7, 7, 7};
        SelectionSort.sortRecursivo(v5, 0);
        assertArrayEquals(esperado5, v5);

        int[] v6 = {10};
        int[] esperado6 = {10};
        SelectionSort.sortRecursivo(v6, 0);
        assertArrayEquals(esperado6, v6);

        int[] v7 = {};
        int[] esperado7 = {};
        SelectionSort.sortRecursivo(v7, 0);
        assertArrayEquals(esperado7, v7);
    }
}
