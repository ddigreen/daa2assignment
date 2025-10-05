package algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class SelectionSortTest {

    @Test
    public void testSortEmptyArray() {
        int[] arr = {};
        SelectionSort.sort(arr);
        assertArrayEquals(new int[]{}, arr);
    }

    @Test
    public void testSortSingleElement() {
        int[] arr = {5};
        SelectionSort.sort(arr);
        assertArrayEquals(new int[]{5}, arr);
    }

    @Test
    public void testSortAlreadySorted() {
        int[] arr = {1, 2, 3, 4, 5};
        SelectionSort.sort(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    public void testSortReversed() {
        int[] arr = {5, 4, 3, 2, 1};
        SelectionSort.sort(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    public void testSortWithDuplicates() {
        int[] arr = {3, 2, 3, 1, 2};
        SelectionSort.sort(arr);
        assertArrayEquals(new int[]{1, 2, 2, 3, 3}, arr);
    }
}
