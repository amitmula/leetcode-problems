package array.prefixSum;

import org.junit.Assert;
import org.junit.jupiter.api.Test;

class MinimumSizeSubArraySumTest {
    MinimumSizeSubArraySum problem = new MinimumSizeSubArraySum();
    @Test
    void minSubArrayLen() {
        Assert.assertEquals(2, problem.minSubArrayLen(7, new int[]{2,3,1,2,4,3}));
        Assert.assertEquals(1, problem.minSubArrayLen(4, new int[]{1,4,4}));
        Assert.assertEquals(0, problem.minSubArrayLen(11, new int[]{1,1,1,1,1,1,1,1}));
        Assert.assertEquals(3, problem.minSubArrayLen(11, new int[]{1,2,3,4,5}));
    }
}
