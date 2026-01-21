import java.util.Arrays;

public class DuplicateZeros {
  public static void main(String args[]) {
//    int[] arr = {1, 0, 2, 3, 0, 4, 5, 0};
    int[] arr1 = {1, 2, 3, 0, 0, 0};
    int[] arr2 = {2, 5, 6};
    Solution solution = new Solution();
//    solution.printArr(solution.duplicateZeros(arr));

    solution.printArr(solution.merge(arr1, arr1.length, arr2, arr2.length));
  }
}

class Solution {
  public int[] duplicateZeros(int[] arr) {
    int[] resArr = new int[arr.length];
    int j = 0;
    for (int i = 0; i < resArr.length; i++) {
      resArr[i] = arr[j];
      if (arr[j++] == 0) {
        resArr[i++] = 0;
      }
    }
    //copyArr(resArr, arr);
    arr = Arrays.copyOf(resArr, resArr.length);
    return arr;
  }

  public int[] merge(int[] nums1, int m, int[] nums2, int n) {
    //int[] resArr = new int[m];
    int arr1Index = m - n - 1;
    int arr2Index = n - 1;
    for (int i = m-1; i >= 0; i--) {
      if (arr2Index >= 0 && arr1Index >= 0) {
        if (nums2[arr2Index] > nums1[arr1Index]) {
          nums1[i] = nums2[arr2Index--];
        } else {
          nums1[i] = nums1[arr1Index--];
        }
      } else if (arr2Index >= 0) {
        nums1[i] = nums2[arr2Index--];
      } else {
        nums1[i] = nums1[arr1Index--];
      }
      printArr(nums1);
    }
//    nums1 = Arrays.copyOf(resArr, resArr.length);
    return nums1;
  }

  public void printArr(int arr[]) {
    System.out.println(Arrays.toString(arr));
  }

  private void copyArr(int[] src, int[] dest) {
      for(int i=0; i< src.length; i++) {
          dest[i] = src[i];
      }
  }
}
