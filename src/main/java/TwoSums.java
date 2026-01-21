import java.util.HashMap;
import java.util.Map;

public class TwoSums {

    public static void main(String args[]) {
        int arr[] = { 5, 6 };
        int target = 11;
        TwoSums obj = new TwoSums();
        obj.printArray(obj.twoSum(arr, target));
    }

    public int[] twoSum(int[] nums, int target) {
        int[] res = new int[2];
        Map<Integer, Integer> numPositionMap = new HashMap<>();
        for(int i=0; i < nums.length; i++) {
            res[0] = i;
            int numToFind = target - nums[i];
            if(numPositionMap.keySet().contains(numToFind)) {
                res[1] = numPositionMap.get(numToFind);
                break;
            }
            numPositionMap.put(nums[i], i);
        }
        return res;
    }

    /*private void sort(int[] nums) {
        for(int i=1; i< nums.length; i ++) {
            int key  = nums[i];
            int j = i-1;
            while(j >= 0 && nums[j] > key) {
                nums[j+1] = nums[j];
                j--;
            }
            nums[j+1] = key;
        }
    }*/

    private void printArray(int[] arr) {
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
