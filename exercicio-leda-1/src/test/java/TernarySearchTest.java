import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TernarySearchTest {

    @Test
    public void testBuscaTernariaElementoExistente() {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        TernarySearch search = new TernarySearch();
        int comparisons = search.buscaTernaria(array, 7);
        assertTrue(comparisons >= 1);
    }

    @Test
    public void testBuscaTernariaElementoNaoExistente() {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        TernarySearch search = new TernarySearch();
        int comparisons = search.buscaTernaria(array, 11);
        assertEquals(-1, comparisons);
    }

    @Test
    public void testBuscaTernariaPrimeiroElemento() {
        int[] array = {1, 2, 3, 4, 5};
        TernarySearch search = new TernarySearch();
        int comparisons = search.buscaTernaria(array, 1);
        assertTrue(comparisons >= 1);
    }

    @Test
    public void testBuscaTernariaUltimoElemento() {
        int[] array = {1, 2, 3, 4, 5};
        TernarySearch search = new TernarySearch();
        int comparisons = search.buscaTernaria(array, 5);
        assertTrue(comparisons >= 1);
    }

    @Test
    public void testBuscaTernariaArrayVazio() {
        int[] array = {};
        TernarySearch search = new TernarySearch();
        int comparisons = search.buscaTernaria(array, 5);
        assertEquals(-1, comparisons);
    }

    @Test
    public void testBuscaTernariaArrayUmElementoExistente() {
        int[] array = {10};
        TernarySearch search = new TernarySearch();
        int comparisons = search.buscaTernaria(array, 10);
        assertTrue(comparisons >= 0);
    }

    @Test
    public void testBuscaTernariaArrayUmElementoNaoExistente() {
        int[] array = {10};
        TernarySearch search = new TernarySearch();
        int comparisons = search.buscaTernaria(array, 5);
        assertEquals(-1, comparisons);
    }
}