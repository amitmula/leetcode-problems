package array.sorting;

import org.junit.Assert;
import org.junit.jupiter.api.Test;

class InsertionSortTest {

    InsertionSort insertionSort = new InsertionSort();
    @Test
    void sort() {
        Assert.assertArrayEquals(new int[]{1,2,3,4,5}, insertionSort.sort(new int[]{5,4,3,2,1}));
    }
}