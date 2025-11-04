import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import sorting.MergeSort;

public class MergeSortTest {

    MergeSort sorting = new MergeSort(); 
    int[] v;

    @Test
    public void mergeOrdenadosCrescente() {
        v = new int[]{1, 2, 3, 4, 5};
        int[] v2 = new int[]{6, 7, 8, 9, 10};
        int[] resultado = sorting.mergeOrdenadosCrescente(v, v2);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, resultado);

        v = new int[]{1};
        v2 = new int[]{2};
        resultado = sorting.mergeOrdenadosCrescente(v, v2);
        assertArrayEquals(new int[]{1, 2}, resultado);

        v = new int[]{1};
        v2 = new int[]{-1};
        resultado = sorting.mergeOrdenadosCrescente(v, v2);
        assertArrayEquals(new int[]{-1, 1}, resultado);

        v = new int[]{-1};
        v2 = new int[]{-2};
        resultado = sorting.mergeOrdenadosCrescente(v, v2);
        assertArrayEquals(new int[]{-2, -1}, resultado);
    }
}




