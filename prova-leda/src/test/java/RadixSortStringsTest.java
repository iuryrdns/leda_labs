import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RadixSortStringsTest {

	private RadixSortStrings rss;

	@BeforeEach
	public void setUp() {
		rss = new RadixSortStrings();
	}

	@Test
	public void testBasicStringSort() {
		String v = {"COW", "DOG", "SEA", "RUG", "ROW", "MOB", "BOX", "TAB", "BAR", "EAR", "TAR", "DIG", "BIG", "TEA", "NOW", "FOX"};
		String expected = {"BAR", "BIG", "BOX", "COW", "DIG", "DOG", "EAR", "FOX", "MOB", "NOW", "ROW", "RUG", "SEA", "TAB", "TAR", "TEA"};
		assertArrayEquals(expected, rss.radixSortStrings(v, 3));
	}

	@Test
	public void testSortWithNumbers() {
		String v = {"170", "045", "075", "090", "002", "802", "024", "066"};
		String expected = {"002", "024", "045", "066", "075", "090", "170", "802"};
		assertArrayEquals(expected, rss.radixSortStrings(v, 3));
	}

	@Test
	public void testAlreadySorted() {
		String v = {"apple", "apply", "beach", "being"};
		String expected = {"apple", "apply", "beach", "being"};
		assertArrayEquals(expected, rss.radixSortStrings(v, 5));
	}

	@Test
	public void testReverseSorted() {
		String v = {"zebra", "world", "hello", "apple"};
		String expected = {"apple", "hello", "world", "zebra"};
		assertArrayEquals(expected, rss.radixSortStrings(v, 5));
	}

	@Test
	public void testEmptyArray() {
		String v = {};
		String expected = {};
		assertArrayEquals(expected, rss.radixSortStrings(v, 0));
	}

	@Test
	public void testSingleElementArray() {
		String v = {"alone"};
		String expected = {"alone"};
		assertArrayEquals(expected, rss.radixSortStrings(v, 5));
	}
}
