package array.prefixSum;

import org.junit.Assert;
import org.junit.jupiter.api.Test;

class EvenSumDifferenceTest {

    EvenSumDifference problem = new EvenSumDifference();

    @Test
    void countPartitions() {
        Assert.assertEquals(4, problem.countPartitions(new int[] {10,10,3,7,6}));
        Assert.assertEquals(0, problem.countPartitions(new int[] {1,2,2}));
        Assert.assertEquals(3, problem.countPartitions(new int[] {2,4,6,8}));
    }
}