import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ArrayInverterTest {

    @Test
    public void testInverteArrayPar() {
        int[] array = {1, 2, 3, 4};
        ArrayInverter inverter = new ArrayInverter();
        int calls = inverter.inverteArray(array, 0, array.length - 1);
        assertArrayEquals(new int[]{4, 3, 2, 1}, array);
        assertTrue(calls > 0);
    }

    @Test
    public void testInverteArrayImpar() {
        int[] array = {1, 2, 3, 4, 5};
        ArrayInverter inverter = new ArrayInverter();
        int calls = inverter.inverteArray(array, 0, array.length - 1);
        assertArrayEquals(new int[]{5, 4, 3, 2, 1}, array);
        assertTrue(calls > 0);
    }

    @Test
    public void testInverteArrayVazio() {
        int[] array = {};
        ArrayInverter inverter = new ArrayInverter();
        int calls = inverter.inverteArray(array, 0, array.length - 1);
        assertArrayEquals(new int[]{}, array);
        assertEquals(0, calls);
    }

    @Test
    public void testInverteArrayUmElemento() {
        int[] array = {10};
        ArrayInverter inverter = new ArrayInverter();
        int calls = inverter.inverteArray(array, 0, array.length - 1);
        assertArrayEquals(new int[]{10}, array);
        assertEquals(0, calls);
    }
}