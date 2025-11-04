import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;

// Para testar a estabilidade, precisamos de um objeto com chave e valor original.
class Pair implements Comparable<Pair> {
	int key;
	int originalIndex;

	public Pair(int key, int originalIndex) {
		this.key = key;
		this.originalIndex = originalIndex;
	}

	@Override
	public int compareTo(Pair other) {
		return Integer.compare(this.key, other.key);
	}

	@Override
	public String toString() {
		return "(" + key + ", " + originalIndex + ")";
	}
}

public class StableQuickSortTest {

	private StableQuickSort sqs;

	@BeforeEach
	public void setUp() {
		sqs = new StableQuickSort();
	}

	@Test
	public void testSimpleSort() {
		int v = {7, 2, 1, 6, 8, 5, 3, 4};
		int expected = {1, 2, 3, 4, 5, 6, 7, 8};
		assertArrayEquals(expected, sqs.stableQuickSort(v));
	}

	@Test
	public void testWithDuplicates() {
		int v = {5, 2, 8, 2, 5, 1};
		int expected = {1, 2, 2, 5, 5, 8};
		assertArrayEquals(expected, sqs.stableQuickSort(v));
	}

	@Test
	public void testStability() {
		// Cria pares (chave, indice_original)
		Pair pairs = {
			new Pair(5, 0),
			new Pair(2, 1),
			new Pair(8, 2),
			new Pair(2, 3), // Duplicado de chave 2
			new Pair(5, 4), // Duplicado de chave 5
			new Pair(1, 5)
		};

		Pair sortedPairs = sqs.stableQuickSort(pairs);

		// A ordem esperada para as chaves é 1, 2, 2, 5, 5, 8
		// A estabilidade exige que o par (2,1) venha antes de (2,3)
		// e que o par (5,0) venha antes de (5,4)

		assertEquals(1, sortedPairs.key);

		assertEquals(2, sortedPairs.key);
		assertEquals(1, sortedPairs.originalIndex); // (2,1)

		assertEquals(2, sortedPairs.key);
		assertEquals(3, sortedPairs.originalIndex); // (2,3)

		assertEquals(5, sortedPairs.key);
		assertEquals(0, sortedPairs.originalIndex); // (5,0)

		assertEquals(5, sortedPairs.key);
		assertEquals(4, sortedPairs.originalIndex); // (5,4)

		assertEquals(8, sortedPairs.key);
	}

	@Test
	public void testEmptyArray() {
		int v = {};
		assertArrayEquals(new int{}, sqs.stableQuickSort(v));
	}

	@Test
	public void testSingleElementArray() {
		int v = {42};
		assertArrayEquals(new int{42}, sqs.stableQuickSort(v));
	}
}

