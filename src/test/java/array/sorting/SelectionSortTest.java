package array.sorting;

import org.junit.Assert;

class SelectionSortTest {

    @org.junit.jupiter.api.Test
    void sort() {
        SelectionSort sSort = new SelectionSort();
        Assert.assertArrayEquals(new int[]{1,2,3,5,6}, sSort.sort(new int[]{6,5,3,2,1}));
    }
}