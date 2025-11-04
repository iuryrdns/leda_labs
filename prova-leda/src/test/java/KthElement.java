import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class KthElementTest {

	private KthElementInUnion ke;

	@BeforeEach
	public void setUp() {
		ke = new KthElementInUnion();
	}

	@Test
	public void testKthElementBasic() {
		int v1 = {2, 3, 6, 7, 9};
		int v2 = {1, 4, 8, 10};
		// União conceitual: {1, 2, 3, 4, 6, 7, 8, 9, 10}
		assertEquals(6, ke.kthElement(v1, v2, 5)); // 5º elemento é 6
	}

	@Test
	public void testKthElementFromFirstArray() {
		int v1 = {100, 200, 300};
		int v2 = {1, 2, 3};
		assertEquals(100, ke.kthElement(v1, v2, 4));
	}

	@Test
	public void testKthElementFromSecondArray() {
		int v1 = {10, 20, 30};
		int v2 = {5, 15, 25, 35};
		assertEquals(15, ke.kthElement(v1, v2, 3));
	}

	@Test
	public void testKthIsFirstElement() {
		int v1 = {5, 8, 10};
		int v2 = {3, 6, 9};
		assertEquals(3, ke.kthElement(v1, v2, 1));
	}

	@Test
	public void testKthIsLastElement() {
		int v1 = {5, 8, 10};
		int v2 = {3, 6, 12};
		assertEquals(12, ke.kthElement(v1, v2, 6));
	}

	@Test
	public void testWithOneEmptyArray() {
		int v1 = {};
		int v2 = {10, 20, 30, 40};
		assertEquals(30, ke.kthElement(v1, v2, 3));
	}

	@Test
	public void testWithDifferentSizes() {
		int v1 = {1, 2, 3, 4, 5, 6};
		int v2 = {100, 200};
		assertEquals(5, ke.kthElement(v1, v2, 5));
		assertEquals(200, ke.kthElement(v1, v2, 8));
	}
}
