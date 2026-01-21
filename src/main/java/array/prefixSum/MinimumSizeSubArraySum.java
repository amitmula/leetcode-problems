package array.prefixSum;

/*
Minimum Size Subarray Sum
----------------------------------
Given an array of positive integers nums and a positive integer target, return the minimal length of a subarray whose sum is greater than or equal to target. If there is no such subarray, return 0 instead.
Example 1:
Input: target = 7, nums = [2,3,1,2,4,3]
Output: 2
Explanation: The subarray [4,3] has the minimal length under the problem constraint.

Example 2:
Input: target = 4, nums = [1,4,4]
Output: 1

Example 3:
Input: target = 11, nums = [1,1,1,1,1,1,1,1]
Output: 0

*/
public class MinimumSizeSubArraySum {
    public int minSubArrayLen(int target, int[] nums) {
        int sum = 0, minSize = Integer.MAX_VALUE, right = 0, left = 0;
        while(sum <= target && right < nums.length) {
            sum += nums[right];
            if(sum >= target) {
                if(right-left < minSize) {
                    minSize = right-left+1;
                }
                left++;
                right = left-1;
                sum=0;
            }
            right++;
        }
        return minSize == Integer.MAX_VALUE ? 0 : minSize;
    }
}
