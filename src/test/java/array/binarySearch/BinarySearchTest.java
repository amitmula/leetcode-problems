package array.binarySearch;

import org.junit.Assert;
import org.junit.jupiter.api.Test;

class BinarySearchTest {

    BinarySearch problem = new BinarySearch();

    @Test
    void search() {
        Assert.assertEquals(4, problem.searchIterative(new int[]{-1,0,3,5,9,12}, 9));
        Assert.assertEquals(-1, problem.searchIterative(new int[]{-1,0,3,5,9,12}, 2));
        Assert.assertEquals(5, problem.searchIterative(new int[]{-1,0,3,5,9,12}, 12));
        Assert.assertEquals(0, problem.searchIterative(new int[]{-1,0,3,5,9,12}, -1));
    }

    @Test
    void searchRecursive() {
        Assert.assertEquals(-1, problem.searchRecursive(new int[]{2,5}, 0));
        Assert.assertEquals(-1, problem.searchRecursive(new int[]{-1,0,3,5,9,12}, 2));
        Assert.assertEquals(5, problem.searchRecursive(new int[]{-1,0,3,5,9,12}, 12));
        Assert.assertEquals(0, problem.searchRecursive(new int[]{-1,0,3,5,9,12}, -1));
    }
}